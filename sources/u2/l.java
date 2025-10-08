package u2;

import java.util.LinkedHashMap;

/* loaded from: classes12.dex */
public abstract class l {
    public static final Object a(k kVar, n0 key) {
        kotlin.jvm.internal.o.g(kVar, "<this>");
        kotlin.jvm.internal.o.g(key, "key");
        Object obj = ((LinkedHashMap) kVar.f369068d).get(key);
        if (obj == null) {
            return null;
        }
        return obj;
    }
}
