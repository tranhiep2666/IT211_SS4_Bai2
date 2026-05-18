package com.example.it211_ss4_bai2;

import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

    @PostMapping
    public Order createOrder(@RequestBody Order request) {

        return new Order(
                UUID.randomUUID().toString(),
                request.getCustomerName(),
                request.getAddress(),
                request.getProductId(),
                request.getQuantity()
        );
    }
}
