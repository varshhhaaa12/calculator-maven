package com.example;

import org.junit.Test;
import static org.junit.Assert.*;

public class CalculatorTest {

    Calculator c = new Calculator();

    @Test
    public void testAdd() {
        assertEquals(15, c.add(10,5));
    }

    @Test
    public void testSub() {
        assertEquals(5, c.sub(10,5));
    }
}
