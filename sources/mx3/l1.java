package mx3;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes4.dex */
public @interface l1 {
    String extra() default "";

    int flag() default 0;

    int resType() default 1;
}
