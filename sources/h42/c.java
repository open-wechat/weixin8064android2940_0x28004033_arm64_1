package h42;

import com.tencent.mm.sdk.platformtools.q3;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import ph5.z;

/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a */
    public volatile boolean f258921a;

    /* renamed from: b */
    public final ConcurrentHashMap f258922b;

    /* renamed from: c */
    public final q3 f258923c;

    public c(String threadTag) {
        kotlin.jvm.internal.o.g(threadTag, "threadTag");
        this.f258922b = new ConcurrentHashMap();
        q3 q3Var = new q3(threadTag);
        q3Var.setLogging(false);
        this.f258923c = q3Var;
    }

    public final void a(d observer) {
        kotlin.jvm.internal.o.g(observer, "observer");
        this.f258922b.put(observer, new Object());
    }

    public final void b(a event) {
        kotlin.jvm.internal.o.g(event, "event");
        if (this.f258921a) {
            return;
        }
        for (Map.Entry entry : this.f258922b.entrySet()) {
            if (((d) entry.getKey()).m0(this, event)) {
                d dVar = (d) entry.getKey();
                if (z.E(dVar.f361587e, dVar.f361586d)) {
                    if (((d) entry.getKey()).l0()) {
                        this.f258923c.post(new b(entry, event));
                    } else {
                        ((d) entry.getKey()).n0(event);
                    }
                }
            }
        }
    }

    public final void c() {
        this.f258921a = true;
        this.f258923c.quitSafely();
        Iterator it = this.f258922b.entrySet().iterator();
        while (it.hasNext()) {
            ((d) ((Map.Entry) it.next()).getKey()).o0();
        }
        this.f258922b.clear();
    }

    public final void d(d dVar) {
        if (dVar != null) {
            ConcurrentHashMap concurrentHashMap = this.f258922b;
            if (concurrentHashMap.containsKey(dVar)) {
                concurrentHashMap.remove(dVar);
            }
        }
    }
}
