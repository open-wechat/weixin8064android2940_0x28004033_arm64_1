package r41;

import java.util.HashMap;

/* loaded from: classes8.dex */
public final class b {
    public b(kotlin.jvm.internal.i iVar) {
    }

    public final d a(String appId) {
        kotlin.jvm.internal.o.g(appId, "appId");
        HashMap map = d.f341920d;
        synchronized (map) {
            d dVar = (d) map.get(appId);
            if (dVar != null) {
                return dVar;
            }
            d dVar2 = new d(appId);
            map.put(appId, dVar2);
            return dVar2;
        }
    }
}
