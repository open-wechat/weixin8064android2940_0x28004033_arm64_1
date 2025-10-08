package e6;

/* loaded from: classes14.dex */
public final class i extends b {
    public i() {
        super(null);
    }

    @Override // e6.b
    public boolean a(k kVar, f fVar, f fVar2) {
        synchronized (kVar) {
            if (kVar.f218954e != fVar) {
                return false;
            }
            kVar.f218954e = fVar2;
            return true;
        }
    }

    @Override // e6.b
    public boolean b(k kVar, Object obj, Object obj2) {
        synchronized (kVar) {
            if (kVar.f218953d != obj) {
                return false;
            }
            kVar.f218953d = obj2;
            return true;
        }
    }

    @Override // e6.b
    public boolean c(k kVar, j jVar, j jVar2) {
        synchronized (kVar) {
            if (kVar.f218955f != jVar) {
                return false;
            }
            kVar.f218955f = jVar2;
            return true;
        }
    }

    @Override // e6.b
    public void d(j jVar, j jVar2) {
        jVar.f218948b = jVar2;
    }

    @Override // e6.b
    public void e(j jVar, Thread thread) {
        jVar.f218947a = thread;
    }
}
