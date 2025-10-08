package ke3;

import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes11.dex */
public enum a {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public final List f288951d = new CopyOnWriteArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final Map f288952e = new ConcurrentHashMap();

    a() {
    }

    public c a(Class cls) {
        return (c) ((ConcurrentHashMap) this.f288952e).get(cls);
    }

    public void b(Map map) {
        Iterator it = ((CopyOnWriteArrayList) this.f288951d).iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            if (map.containsKey(cVar.b())) {
                cVar.c(map);
            }
        }
    }

    public void c(String str) {
        m2.j("MicroMsg.DiagnosticManager", "received cmd: %s", str);
        b(da.c(str, "cmd", null));
    }

    public void d(c cVar) {
        Map map = this.f288952e;
        if (((ConcurrentHashMap) map).containsKey(cVar.getClass())) {
            return;
        }
        ((CopyOnWriteArrayList) this.f288951d).add(cVar);
        ((ConcurrentHashMap) map).put(cVar.getClass(), cVar);
        cVar.d();
    }
}
