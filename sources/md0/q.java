package md0;

import java.util.HashMap;

/* loaded from: classes11.dex */
public final class q {
    public q(kotlin.jvm.internal.i iVar) {
    }

    public final t a(String engineGroupId) {
        kotlin.jvm.internal.o.g(engineGroupId, "engineGroupId");
        if (engineGroupId.length() == 0) {
            return null;
        }
        HashMap map = t.f303923g;
        if (!map.containsKey(engineGroupId)) {
            map.put(engineGroupId, new t());
        }
        return (t) map.get(engineGroupId);
    }
}
