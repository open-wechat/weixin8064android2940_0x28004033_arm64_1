package ph5;

import java.util.Collections;
import java.util.Set;

/* loaded from: classes8.dex */
public abstract class o1 {
    public static final Set a(Object obj) {
        Set setSingleton = Collections.singleton(obj);
        kotlin.jvm.internal.o.f(setSingleton, "singleton(...)");
        return setSingleton;
    }
}
