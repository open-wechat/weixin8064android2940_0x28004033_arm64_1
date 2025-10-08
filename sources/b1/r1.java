package b1;

import j1.p4;
import j1.r4;
import j1.u2;
import java.util.LinkedHashMap;
import kotlin.coroutines.Continuation;
import x0.e3;
import x0.f3;

/* loaded from: classes12.dex */
public final class r1 implements f3 {

    /* renamed from: t, reason: collision with root package name */
    public static final s1.x f10792t = s1.b.a(l1.f10734d, m1.f10742d);

    /* renamed from: a, reason: collision with root package name */
    public final a1 f10793a;

    /* renamed from: d, reason: collision with root package name */
    public float f10796d;

    /* renamed from: e, reason: collision with root package name */
    public int f10797e;

    /* renamed from: l, reason: collision with root package name */
    public boolean f10804l;

    /* renamed from: m, reason: collision with root package name */
    public o2.p1 f10805m;

    /* renamed from: q, reason: collision with root package name */
    public boolean f10809q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f10810r;

    /* renamed from: b, reason: collision with root package name */
    public final u2 f10794b = r4.c(a.f10583a, null, 2, null);

    /* renamed from: c, reason: collision with root package name */
    public final y0.o f10795c = new y0.p();

    /* renamed from: f, reason: collision with root package name */
    public i3.f f10798f = new i3.g(1.0f, 1.0f);

    /* renamed from: g, reason: collision with root package name */
    public boolean f10799g = true;

    /* renamed from: h, reason: collision with root package name */
    public final f3 f10800h = new x0.r(new q1(this));

    /* renamed from: i, reason: collision with root package name */
    public final boolean f10801i = true;

    /* renamed from: j, reason: collision with root package name */
    public int f10802j = -1;

    /* renamed from: k, reason: collision with root package name */
    public final k1.i f10803k = new k1.i(new androidx.compose.foundation.lazy.layout.t[16], 0);

    /* renamed from: n, reason: collision with root package name */
    public final o2.q1 f10806n = new o1(this);

    /* renamed from: o, reason: collision with root package name */
    public di5.l f10807o = n1.f10747d;

    /* renamed from: p, reason: collision with root package name */
    public final u2 f10808p = r4.c(null, null, 2, null);

    /* renamed from: s, reason: collision with root package name */
    public final androidx.compose.foundation.lazy.layout.v f10811s = new androidx.compose.foundation.lazy.layout.v();

    public r1(int i16, int i17) {
        this.f10793a = new a1(i16, i17);
    }

    public static Object g(r1 r1Var, int i16, int i17, Continuation continuation, int i18, Object obj) {
        if ((i18 & 2) != 0) {
            i17 = 0;
        }
        Object objA = e3.a(r1Var.f10800h, null, new p1(r1Var, i16, i17, null), continuation, 1, null);
        return objA == uh5.a.f373049d ? objA : oh5.f0.f319900a;
    }

    @Override // x0.f3
    public Object a(w0.k2 k2Var, di5.p pVar, Continuation continuation) {
        Object objA = ((x0.r) this.f10800h).a(k2Var, pVar, continuation);
        return objA == uh5.a.f373049d ? objA : oh5.f0.f319900a;
    }

    @Override // x0.f3
    public boolean b() {
        return ((x0.r) this.f10800h).b();
    }

    @Override // x0.f3
    public float c(float f16) {
        return ((x0.r) this.f10800h).c(f16);
    }

    public final int d() {
        return ((Number) ((p4) this.f10793a.f10589c).getValue()).intValue();
    }

    public final int e() {
        return ((Number) ((p4) this.f10793a.f10590d).getValue()).intValue();
    }

    public final l0 f() {
        return (l0) ((p4) this.f10794b).getValue();
    }

    public final void h(int i16, int i17) {
        a1 a1Var = this.f10793a;
        a1Var.a(i16, i17);
        a1Var.f10592f = null;
        o oVar = (o) ((p4) this.f10808p).getValue();
        if (oVar != null) {
            ((LinkedHashMap) oVar.f10751d).clear();
            oVar.f10752e = ph5.q0.f327432d;
            oVar.f10753f = -1;
            oVar.f10754g = 0;
            oVar.f10755h = -1;
            oVar.f10756i = 0;
        }
        o2.p1 p1Var = this.f10805m;
        if (p1Var != null) {
            ((q2.w) p1Var).i();
        }
    }

    public final void i(q itemProvider) {
        Integer num;
        kotlin.jvm.internal.o.g(itemProvider, "itemProvider");
        a1 a1Var = this.f10793a;
        a1Var.getClass();
        Object obj = a1Var.f10592f;
        int iIntValue = a1Var.f10587a;
        if (obj != null) {
            s sVar = (s) itemProvider;
            if ((iIntValue >= sVar.e() || !kotlin.jvm.internal.o.b(obj, sVar.c(iIntValue))) && (num = (Integer) sVar.b().get(obj)) != null) {
                iIntValue = num.intValue();
            }
        }
        a1Var.a(iIntValue, a1Var.f10588b);
    }
}
