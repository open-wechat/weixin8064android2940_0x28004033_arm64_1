package se2;

import qe2.z2;
import wq4.mm1;
import wq4.tr1;

/* loaded from: classes3.dex */
public final class m1 implements rb2.r0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u1 f355072a;

    public m1(u1 u1Var) {
        this.f355072a = u1Var;
    }

    @Override // rb2.r0
    public void a(int i16, int i17, String str, mm1 resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        u1 u1Var = this.f355072a;
        if (i16 == 0 && i17 == 0) {
            ((z2) u1Var.f355118a.P0(z2.class)).U3((tr1) resp.getCustom(1));
            ((z2) u1Var.f355118a.P0(z2.class)).L3(resp);
            ah0.v.V(new q1(u1Var, true));
        }
        u1Var.getClass();
        ah0.v.V(new t1(u1Var, 8));
        u1Var.f355130m = false;
    }
}
