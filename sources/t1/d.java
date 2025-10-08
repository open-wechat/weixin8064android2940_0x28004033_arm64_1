package t1;

import java.util.List;

/* loaded from: classes12.dex */
public final class d extends e {
    public d(int i16, s invalid) {
        di5.l aVar;
        kotlin.jvm.internal.o.g(invalid, "invalid");
        synchronized (z.f360214b) {
            List list = z.f360219g;
            List listT0 = list.isEmpty() ^ true ? ph5.n0.T0(list) : null;
            if (listT0 != null) {
                aVar = (di5.l) ph5.n0.z0(listT0);
                if (aVar == null) {
                    aVar = new a(listT0);
                }
            } else {
                aVar = null;
            }
        }
        super(i16, invalid, null, aVar);
    }

    @Override // t1.e, t1.m
    public void c() {
        synchronized (z.f360214b) {
            int i16 = this.f360162d;
            if (i16 >= 0) {
                z.s(i16);
                this.f360162d = -1;
            }
        }
    }

    @Override // t1.e, t1.m
    public void j(m snapshot) {
        kotlin.jvm.internal.o.g(snapshot, "snapshot");
        m0.a();
        throw null;
    }

    @Override // t1.e, t1.m
    public void k(m snapshot) {
        kotlin.jvm.internal.o.g(snapshot, "snapshot");
        m0.a();
        throw null;
    }

    @Override // t1.e, t1.m
    public void l() {
        z.a();
    }

    @Override // t1.e, t1.m
    public m r(di5.l lVar) {
        return (m) z.f(new y(new c(lVar)));
    }

    @Override // t1.e
    public p t() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot".toString());
    }

    @Override // t1.e
    public e y(di5.l lVar, di5.l lVar2) {
        return (e) ((m) z.f(new y(new b(lVar, lVar2))));
    }
}
