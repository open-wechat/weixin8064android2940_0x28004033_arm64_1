package com.tencent.wcdb;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.TYPE})
@Retention(RetentionPolicy.SOURCE)
/* loaded from: classes11.dex */
public @interface FTSModule {
    String externalTable() default "";

    String tokenizer() default "";

    String[] tokenizerParameters() default {};

    FTSVersion version() default FTSVersion.NONE;
}
