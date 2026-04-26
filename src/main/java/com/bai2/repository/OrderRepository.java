package com.bai2.repository;

import com.bai2.entity.Order;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface OrderRepository extends JpaRepository<Order, Long> {

    @Modifying
    @Transactional
    @Query("""
        UPDATE Order o 
        SET o.status = 'CANCELLED' 
        WHERE o.id = :orderId 
        AND o.status <> 'DELIVERED'
    """)
    int cancelFraudulentOrder(@Param("orderId") Long orderId);
}