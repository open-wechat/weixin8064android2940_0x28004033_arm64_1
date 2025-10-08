package com.tencent.wcdb;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.FIELD})
@Retention(RetentionPolicy.SOURCE)
/* loaded from: classes11.dex */
public @interface WCDBField {
    String columnName() default "";

    boolean enableAutoIncrementForExistingTable() default false;

    boolean isAutoIncrement() default false;

    boolean isNotIndexed() default false;

    boolean isNotNull() default false;

    boolean isPrimary() default false;

    boolean isUnique() default false;
}
