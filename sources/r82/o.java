package r82;

import kotlinx.coroutines.b3;
import kotlinx.coroutines.r3;
import md2.k4;

/* loaded from: classes.dex */
public final class o implements b92.y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f343262a;

    public o(q qVar) {
        this.f343262a = qVar;
    }

    @Override // b92.y
    public void a(di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        b32.s1 s1VarB = b32.h.f11556a.b(((zd2.v0) this.f343262a.business(zd2.v0.class)).f444185n);
        if (s1VarB != null) {
            k4.f304092a.Z(s1VarB.I0(), new n(callback));
        }
    }

    @Override // b92.y
    public kotlinx.coroutines.x0 b() {
        kotlinx.coroutines.x0 x0Var = this.f343262a.f343285n;
        if (x0Var != null) {
            return x0Var;
        }
        Object objA = r3.a(null, 1, null);
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        return kotlinx.coroutines.y0.a(((b3) objA).plus(kotlinx.coroutines.internal.b0.f293133a));
    }

    @Override // b92.y
    public String c() {
        b32.g gVar = b32.h.f11556a;
        zd2.v0 v0Var = (zd2.v0) this.f343262a.business(zd2.v0.class);
        b32.s1 s1VarB = gVar.b(v0Var != null ? v0Var.f444185n : null);
        return s1VarB != null ? s1VarB.I0() : "";
    }
}
