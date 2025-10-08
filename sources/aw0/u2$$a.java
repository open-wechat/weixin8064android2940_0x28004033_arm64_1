package aw0;

import java.util.Iterator;

/* loaded from: classes7.dex */
public final /* synthetic */ class u2$$a implements hb0.s0 {
    @Override // hb0.s0
    public final void l(hb0.p0 p0Var) {
        zq.q qVar;
        Iterator it = ((zq.e) ((zq.c) zq.g.f(hb0.t0.class)).all()).iterator();
        do {
            zq.f fVar = (zq.f) it;
            if (!fVar.hasNext()) {
                return;
            } else {
                qVar = (zq.q) fVar.next();
            }
        } while (!zq.g.d(zq.g.f446839c, qVar));
        s.e.a((zq.n) qVar.get());
        throw null;
    }
}
