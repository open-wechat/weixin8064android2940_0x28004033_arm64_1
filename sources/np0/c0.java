package np0;

import com.tencent.maas.material.MJMaterialInfo;

/* loaded from: classes6.dex */
public final class c0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j2 f313080d;

    public c0(j2 j2Var) {
        this.f313080d = j2Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Object obj2;
        nq0.f fVar = (nq0.f) obj;
        j2 j2Var = this.f313080d;
        pq0.a0 a0VarT4 = j2Var.t4();
        if (a0VarT4 == null || fVar == null || j2Var.s4().getWidth() <= 0) {
            return;
        }
        if (fVar.f313329a == nq0.a.f313305d) {
            ap0.a0 a0VarR4 = j2Var.r4();
            bg.m mVar = bg.m.Narration;
            a0VarR4.getClass();
            ap0.g gVar = (ap0.g) a0VarR4.C.get(mVar);
            if (gVar != null) {
                ((ho0.s) ((oh5.n) gVar.f8444d).getValue()).a();
            }
        }
        pq0.q qVar = (pq0.q) ph5.n0.X(a0VarT4.f329777g.f329859g);
        j2Var.H = qVar != null ? qVar.z() : 1.0f;
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        j2Var.n4(new s1(j2Var, h0Var, c0Var));
        com.tencent.mm.sdk.platformtools.m2.j("NarrationPanelUIC", "refreshTimbre: nextRoleID = " + ((String) h0Var.f292782d) + ", hasDifferentRoleID = " + c0Var.f292771d, null);
        if (c0Var.f292771d || (obj2 = h0Var.f292782d) == null) {
            j2Var.E = op0.c.f321273f;
        } else {
            op0.c cVarF4 = j2Var.r4().f4((String) obj2);
            MJMaterialInfo mJMaterialInfo = cVarF4 != null ? cVarF4.f321275a : null;
            if (mJMaterialInfo != null) {
                j2Var.E = mJMaterialInfo;
            }
        }
        kotlinx.coroutines.l.d(j2Var.getMainScope(), null, null, new h1(j2Var, fVar, a0VarT4, null), 3, null);
    }
}
