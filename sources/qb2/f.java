package qb2;

import wq4.al2;
import wq4.hj0;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final al2 f334320a;

    /* renamed from: b, reason: collision with root package name */
    public kotlinx.coroutines.x0 f334321b;

    /* renamed from: c, reason: collision with root package name */
    public long f334322c;

    /* renamed from: d, reason: collision with root package name */
    public long f334323d;

    public f(al2 al2Var) {
        this.f334320a = al2Var;
    }

    public final void a(long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ShoppingBubbleReport", "product " + j16 + " start report", null);
        this.f334322c = System.currentTimeMillis();
        this.f334323d = j16;
        kotlinx.coroutines.x0 x0Var = this.f334321b;
        if (x0Var != null) {
            if (x0Var == null) {
                kotlin.jvm.internal.o.o("coroutineScope");
                throw null;
            }
            kotlinx.coroutines.y0.e(x0Var, null, 1, null);
        }
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.x0 x0VarA = kotlinx.coroutines.y0.a(kotlinx.coroutines.internal.b0.f293133a);
        this.f334321b = x0VarA;
        kotlinx.coroutines.l.d(x0VarA, null, null, new e(this, null), 3, null);
    }

    public final void b() {
        al2 al2Var;
        tb2.e eVar = tb2.e.f363001m;
        if (eVar == null || (al2Var = this.f334320a) == null) {
            return;
        }
        int iCurrentTimeMillis = (int) ((System.currentTimeMillis() - this.f334322c) / 1000);
        hj0 hj0VarL0 = md2.k4.f304092a.l0(eVar, 33, String.valueOf(this.f334323d), iCurrentTimeMillis);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ShoppingBubbleReport", "report product " + this.f334323d + " exposed for " + iCurrentTimeMillis, null);
        ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).yc(al2Var, 18054, hj0VarL0);
    }
}
