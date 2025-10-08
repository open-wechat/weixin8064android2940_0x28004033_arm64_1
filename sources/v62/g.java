package v62;

import java.util.Iterator;
import java.util.List;
import ph5.c0;
import r62.q;
import r62.s;
import s62.b1;
import s62.d1;
import s62.e0;
import s62.e1;
import s62.f1;
import s62.g1;
import s62.h0;
import s62.h1;
import s62.i0;
import s62.i1;
import s62.j0;
import s62.j1;
import s62.k0;
import s62.l0;
import s62.n0;
import s62.o0;
import s62.p0;
import s62.r;
import s62.r0;
import s62.s0;
import s62.t0;
import s62.u0;
import s62.v0;
import s62.w0;
import s62.y;

/* loaded from: classes3.dex */
public final class g extends q {

    /* renamed from: a, reason: collision with root package name */
    public final List f379305a;

    public g(tb2.e liveContext) {
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f379305a = c0.i(new s62.c(liveContext), new w0(liveContext), new j0(liveContext), new o0(liveContext), new r(liveContext), new s62.q(liveContext), new j1(liveContext), new s62.j(liveContext), new e0(liveContext), new r0(liveContext), new t0(liveContext), new p0(liveContext), new s62.f(liveContext), new s62.a(liveContext), new b1(liveContext), new d1(liveContext), new s62.p(liveContext), new f1(liveContext), new s62.k(liveContext), new s62.o(liveContext), new s62.i(liveContext), new s62.e(liveContext), new l0(liveContext), new k0(liveContext), new n0(liveContext), new s62.g(liveContext), new e1(liveContext), new i1(liveContext), new h1(liveContext), new s62.b(liveContext), new s62.h(liveContext), new h0(liveContext), new y(liveContext), new s0(liveContext), new g1(liveContext), new i0(liveContext), new u0(liveContext), new v0(liveContext));
    }

    @Override // r62.q
    public boolean b(r62.b respWrapper) {
        kotlin.jvm.internal.o.g(respWrapper, "respWrapper");
        Iterator it = this.f379305a.iterator();
        while (it.hasNext()) {
            ((s) it.next()).b(respWrapper);
        }
        return true;
    }
}
