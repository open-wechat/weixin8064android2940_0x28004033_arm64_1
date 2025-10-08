package uj1;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes9.dex */
public final class h implements r {
    @Override // uj1.r
    public void a(boolean z16, xj1.a aVar) {
        String str = aVar != null ? aVar.field_openid : null;
        if (str == null || str.length() == 0) {
            return;
        }
        k kVar = k.f373408a;
        ConcurrentHashMap concurrentHashMapC = kVar.c();
        kotlin.jvm.internal.o.d(aVar);
        if (concurrentHashMapC.contains(aVar.field_openid)) {
            r rVar = (r) kVar.c().get(aVar.field_openid);
            if (rVar != null) {
                rVar.a(z16, aVar);
            }
            kVar.c().remove(aVar.field_openid);
        }
        if (z16) {
            kVar.d(aVar);
        }
    }

    @Override // uj1.r
    public void c() {
        Iterator it = k.f373408a.c().entrySet().iterator();
        while (it.hasNext()) {
            r.b((r) ((Map.Entry) it.next()).getValue(), false, null, 2, null);
        }
        k.f373408a.c().clear();
    }
}
