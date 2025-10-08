package ic;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes12.dex */
public @interface b {
    boolean isReturnBuffer() default false;

    Class returnType() default h.class;

    boolean uiThread() default true;
}
