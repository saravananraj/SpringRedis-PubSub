package com.redis.redisApp.publisher;

import com.redis.redisApp.entity.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.listener.ChannelTopic;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/product")
public class Publisher {

    @Autowired
    RedisTemplate<String, Object> redisTemplate;

    @Autowired
    ChannelTopic topic;


    @PostMapping
    public String publish(@RequestBody Product product) {
        redisTemplate.convertAndSend(topic.getTopic(), product.toString());
        return "Event Published";
    }

}
