package qk0;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class b {
    public b(i iVar) {
    }

    public final synchronized c a(String bizName, String instanceKey) {
        c cVar;
        o.g(bizName, "bizName");
        o.g(instanceKey, "instanceKey");
        String strConcat = bizName.concat(instanceKey);
        Map map = c.f337754c;
        cVar = (c) ((LinkedHashMap) map).get(strConcat);
        if (cVar == null) {
            cVar = new c(bizName, instanceKey, null);
            map.put(strConcat, cVar);
        }
        return cVar;
    }
}
