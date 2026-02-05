package ru.jabki.x6.notification.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;
import ru.jabki.x6.notification.model.Order;

@Slf4j
@Service
public class X6Consumer {

    @RabbitListener(queues = "x6_queue")
    public void receive(Order order) {
        log.info("\n*--------------------*\n" +
                        "**** Заказ создан ****\n" +
                        "Заказ ID: {}\n" +
                        "Пользователь ID: {}\n" +
                        "Заказ создан: {}\n" +
                        "Товары в заказе: {}\n" +
                        "*--------------------*\n",
                order.getId(),
                order.getUserId(),
                order.getCreatedAt(),
                order.getOrderLines());
    }
}
