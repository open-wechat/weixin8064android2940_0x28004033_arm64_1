package j1;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class b5 {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference f275565a = new AtomicReference(q1.k.f332165a);

    /* renamed from: b, reason: collision with root package name */
    public final Object f275566b = new Object();

    public final Object a() {
        q1.j jVar = (q1.j) this.f275565a.get();
        int iA = jVar.a(Thread.currentThread().getId());
        if (iA >= 0) {
            return jVar.f332164c[iA];
        }
        return null;
    }

    public final void b(Object obj) {
        boolean z16;
        long id6 = Thread.currentThread().getId();
        synchronized (this.f275566b) {
            q1.j jVar = (q1.j) this.f275565a.get();
            int iA = jVar.a(id6);
            if (iA < 0) {
                z16 = false;
            } else {
                jVar.f332164c[iA] = obj;
                z16 = true;
            }
            if (z16) {
                return;
            }
            this.f275565a.set(jVar.b(id6, obj));
        }
    }
}
