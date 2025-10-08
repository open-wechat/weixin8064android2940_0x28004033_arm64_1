package r61;

import wq4.kh5;
import wq4.lh5;

/* loaded from: classes8.dex */
public final class f {

    /* renamed from: a */
    public e65.d f342762a;

    /* renamed from: b */
    public final kh5 f342763b = new kh5();

    public final void a(ge.n nVar, di5.p callback) {
        e65.d dVarZ0;
        kotlin.jvm.internal.o.g(callback, "callback");
        synchronized (this) {
            if (this.f342762a == null) {
                if (nVar != null) {
                    wg0.a aVarI1 = nVar.i1(com.tencent.mm.plugin.appbrand.networking.c0.class);
                    kotlin.jvm.internal.o.d(aVarI1);
                    dVarZ0 = ((com.tencent.mm.plugin.appbrand.networking.c0) aVarI1).z0("/cgi-bin/mmbiz-bin/wxartrappsvr/route", nVar.f70470m, this.f342763b, lh5.class);
                    kotlin.jvm.internal.o.d(dVarZ0);
                } else {
                    com.tencent.mm.plugin.appbrand.networking.c0 c0Var = (com.tencent.mm.plugin.appbrand.networking.c0) uc.f.a(com.tencent.mm.plugin.appbrand.networking.c0.class);
                    dVarZ0 = c0Var != null ? c0Var.z0("/cgi-bin/mmbiz-bin/wxartrappsvr/route", null, this.f342763b, lh5.class) : null;
                    if (dVarZ0 == null) {
                        dVarZ0 = ((e65.q) e65.u.d()).i(c.f342750a);
                        kotlin.jvm.internal.o.f(dVarZ0, "$logic(...)");
                    }
                }
                this.f342762a = dVarZ0;
                ((e65.q) dVarZ0.b(new d(callback))).p(new e(callback));
            }
        }
    }
}
