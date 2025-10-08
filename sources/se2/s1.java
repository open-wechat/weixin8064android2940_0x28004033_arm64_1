package se2;

import qe2.z2;
import wq4.mm1;
import wq4.tr1;

/* loaded from: classes3.dex */
public final class s1 implements rb2.r0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u1 f355106a;

    public s1(u1 u1Var) {
        this.f355106a = u1Var;
    }

    @Override // rb2.r0
    public void a(int i16, int i17, String str, mm1 resp) {
        tr1 tr1Var;
        kotlin.jvm.internal.o.g(resp, "resp");
        u1 u1Var = this.f355106a;
        if (i16 == 0 && i17 == 0) {
            ((z2) u1Var.f355118a.P0(z2.class)).U3((tr1) resp.getCustom(1));
            ((z2) u1Var.f355118a.P0(z2.class)).L3(resp);
            ah0.v.V(new q1(u1Var, true));
        } else {
            xd2.x xVar = ((z2) u1Var.f355118a.P0(z2.class)).f336339m;
            if (xVar == null || (tr1Var = xVar.f422778d) == null) {
                return;
            }
            ah0.v.V(new r1(u1Var, tr1Var));
        }
    }
}
