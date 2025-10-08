package com.tencent.wcdb;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.FIELD})
@Retention(RetentionPolicy.SOURCE)
/* loaded from: classes11.dex */
public @interface WCDBDefault {
    double doubleValue() default 0.0d;

    long intValue() default 0;

    String textValue() default "";
}
