package vi2;

import dz0.w6;

/* loaded from: classes2.dex */
public final class u1 implements yt4.l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p2 f382415a;

    public u1(p2 p2Var) {
        this.f382415a = p2Var;
    }

    @Override // yt4.l0
    public final void onOp(Boolean bool) {
        kotlin.jvm.internal.o.d(bool);
        boolean zBooleanValue = bool.booleanValue();
        p2 p2Var = this.f382415a;
        if (zBooleanValue) {
            p2Var.getClass();
            Object objA = d05.u.f207372a.e(w6.class).a(to2.c0.class);
            kotlin.jvm.internal.o.f(objA, "get(...)");
            b32.i1.Y2((b32.i1) objA, false, null, 2, null);
            return;
        }
        b32.j1 j1Var = p2Var.f382335d;
        if (j1Var != null) {
            ((um2.b) j1Var).e();
        } else {
            kotlin.jvm.internal.o.o("locationWidget");
            throw null;
        }
    }
}
