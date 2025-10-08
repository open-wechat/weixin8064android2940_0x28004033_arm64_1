package rn5;

import un5.v;

/* loaded from: classes14.dex */
public class l {

    /* renamed from: d */
    public final i f347593d;

    public l(i iVar) {
        this.f347593d = iVar;
    }

    public static l b(i iVar) {
        tn5.e eVar = zn5.m.f446396b;
        if (eVar != null) {
            iVar = (i) ((zn5.d) eVar).call(iVar);
        }
        return new l(iVar);
    }

    public final l c(q qVar) {
        return b(new un5.k(this.f347593d, new v(qVar, false, wn5.l.f394046e)));
    }

    public final s e() {
        tn5.c cVar = tn5.d.f366045a;
        return f(new wn5.a(cVar, wn5.e.f394035d, cVar));
    }

    public final s f(r rVar) {
        if (rVar == null) {
            throw new IllegalArgumentException("subscriber can not be null");
        }
        if (this.f347593d == null) {
            throw new IllegalStateException("onSubscribe function can not be null.");
        }
        rVar.f();
        if (!(rVar instanceof yn5.a)) {
            rVar = new yn5.a(rVar);
        }
        try {
            i iVar = this.f347593d;
            if (zn5.m.f446398d != null) {
                zn5.r.f446407e.c().getClass();
            }
            iVar.call(rVar);
            tn5.e eVar = zn5.m.f446402h;
            return eVar != null ? (s) ((zn5.h) eVar).call(rVar) : rVar;
        } catch (Throwable th6) {
            sn5.f.b(th6);
            if (rVar.f347602d.f394052e) {
                zn5.m.a(zn5.m.b(th6));
            } else {
                try {
                    rVar.onError(zn5.m.b(th6));
                } catch (Throwable th7) {
                    sn5.f.b(th7);
                    sn5.i iVar2 = new sn5.i("Error occurred attempting to subscribe [" + th6.getMessage() + "] and then again while trying to pass to onError.", th7);
                    zn5.m.b(iVar2);
                    throw iVar2;
                }
            }
            return co5.g.f25601a;
        }
    }

    public final s g(tn5.b bVar) {
        if (bVar != null) {
            return f(new wn5.a(bVar, wn5.e.f394035d, tn5.d.f366045a));
        }
        throw new IllegalArgumentException("onNext can not be null");
    }

    public final s h(tn5.b bVar, tn5.b bVar2) {
        if (bVar == null) {
            throw new IllegalArgumentException("onNext can not be null");
        }
        if (bVar2 != null) {
            return f(new wn5.a(bVar, bVar2, tn5.d.f366045a));
        }
        throw new IllegalArgumentException("onError can not be null");
    }

    public final s i(r rVar) {
        try {
            rVar.f();
            i iVar = this.f347593d;
            if (zn5.m.f446398d != null) {
                zn5.r.f446407e.c().getClass();
            }
            iVar.call(rVar);
            tn5.e eVar = zn5.m.f446402h;
            return eVar != null ? (s) ((zn5.h) eVar).call(rVar) : rVar;
        } catch (Throwable th6) {
            sn5.f.b(th6);
            try {
                rVar.onError(zn5.m.b(th6));
                return co5.g.f25601a;
            } catch (Throwable th7) {
                sn5.f.b(th7);
                sn5.i iVar2 = new sn5.i("Error occurred attempting to subscribe [" + th6.getMessage() + "] and then again while trying to pass to onError.", th7);
                zn5.m.b(iVar2);
                throw iVar2;
            }
        }
    }
}
