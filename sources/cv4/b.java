package cv4;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX WARN: Method from annotation default annotation not found: creator */
/* JADX WARN: Method from annotation default annotation not found: onProcess */
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes11.dex */
public @interface b {
    Class[] dependencies() default {};
}
