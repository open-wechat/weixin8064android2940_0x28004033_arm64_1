package m3;

/* loaded from: classes14.dex */
public final class h extends b {
    public h() {
        super(null);
    }

    @Override // m3.b
    public boolean a(j jVar, f fVar, f fVar2) {
        synchronized (jVar) {
            if (jVar.f302097e != fVar) {
                return false;
            }
            jVar.f302097e = fVar2;
            return true;
        }
    }

    @Override // m3.b
    public boolean b(j jVar, Object obj, Object obj2) {
        synchronized (jVar) {
            if (jVar.f302096d != obj) {
                return false;
            }
            jVar.f302096d = obj2;
            return true;
        }
    }

    @Override // m3.b
    public boolean c(j jVar, i iVar, i iVar2) {
        synchronized (jVar) {
            if (jVar.f302098f != iVar) {
                return false;
            }
            jVar.f302098f = iVar2;
            return true;
        }
    }

    @Override // m3.b
    public void d(i iVar, i iVar2) {
        iVar.f302091b = iVar2;
    }

    @Override // m3.b
    public void e(i iVar, Thread thread) {
        iVar.f302090a = thread;
    }
}
