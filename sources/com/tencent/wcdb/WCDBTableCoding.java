package com.tencent.wcdb;

import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Inherited
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.SOURCE)
/* loaded from: classes11.dex */
public @interface WCDBTableCoding {
    FTSModule ftsModule() default @FTSModule;

    boolean isWithoutRowId() default false;

    MultiIndexes[] multiIndexes() default {};

    MultiPrimary[] multiPrimaries() default {};

    MultiUnique[] multiUnique() default {};
}
