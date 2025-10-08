package vf5;

import java.util.HashMap;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class a {
    public a(i iVar) {
    }

    public final long a(String key) {
        o.g(key, "key");
        HashMap map = b.f381473b;
        if (!map.containsKey(key)) {
            return 0L;
        }
        Object obj = map.get(key);
        o.d(obj);
        long jLongValue = ((Number) obj).longValue();
        map.remove(key);
        return System.currentTimeMillis() - jLongValue;
    }
}
