package cp0;

import com.tencent.maas.material.MJMaterialInfo;
import com.tencent.maas.model.time.MJTimeRange;
import rq0.y8;

/* loaded from: classes6.dex */
public final class z implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f205126d;

    public z(i1 i1Var) {
        this.f205126d = i1Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        pq0.a0 a0VarK4;
        kp0.h0 h0Var = (kp0.h0) obj;
        i1 i1Var = this.f205126d;
        kp0.f0 f0Var = i1Var.E;
        if (f0Var != null) {
            kotlin.jvm.internal.o.d(h0Var);
            f0Var.setTransitionUiState(h0Var);
        }
        kotlin.jvm.internal.o.d(h0Var);
        kp0.n0 n0Var = h0Var.f293404c;
        if (((n0Var instanceof kp0.m0) || (n0Var instanceof kp0.l0)) && (a0VarK4 = i1Var.k4()) != null) {
            kp0.r rVar = (kp0.r) ph5.n0.Y(h0Var.f293402a, h0Var.f293403b.f293399b);
            if (lo0.i.f298887f == (rVar != null ? rVar.f293443b : null)) {
                pq0.r rVarH4 = i1Var.h4();
                pq0.j0 j0Var = rVarH4 instanceof pq0.j0 ? (pq0.j0) rVarH4 : null;
                if (j0Var == null) {
                    return;
                }
                if (kotlin.jvm.internal.o.b(j0Var.o(), rVar.f293442a.f29674b)) {
                    MJTimeRange mJTimeRangeU = a0VarK4.u(j0Var);
                    y8 y8VarG3 = i1Var.G3();
                    kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
                    y8VarG3.g4(mJTimeRangeU, true);
                    i1Var.G3().I = 1;
                    kotlinx.coroutines.l.d(i1Var.getMainScope(), null, null, new kp0.n(i1Var, mJTimeRangeU, null), 3, null);
                    return;
                }
                MJMaterialInfo mJMaterialInfo = rVar.f293442a;
                String str = mJMaterialInfo.f29674b;
                kotlin.jvm.internal.o.f(str, "getMaterialID(...)");
                if (a0VarK4.d(j0Var, str)) {
                    kp0.f0 f0Var2 = i1Var.E;
                    if (f0Var2 != null) {
                        f0Var2.setSelectedTransitionInfo(rVar);
                    }
                    String str2 = mJMaterialInfo.f29674b;
                    kotlin.jvm.internal.o.f(str2, "getMaterialID(...)");
                    pq0.r rVarN = a0VarK4.n();
                    pq0.j0 j0Var2 = rVarN instanceof pq0.j0 ? (pq0.j0) rVarN : null;
                    if (j0Var2 != null) {
                        a0VarK4.x(j0Var2, str2);
                        a0VarK4.J(nq0.d.f313321f.a(nq0.d.f313320e), null);
                    }
                    MJTimeRange mJTimeRangeU2 = a0VarK4.u(j0Var);
                    y8 y8VarG32 = i1Var.G3();
                    kotlin.jvm.internal.o.f(y8VarG32, "<get-playbackControlUIC>(...)");
                    y8VarG32.g4(mJTimeRangeU2, true);
                    i1Var.G3().I = 1;
                    kotlinx.coroutines.l.d(i1Var.getMainScope(), null, null, new kp0.o(i1Var, mJTimeRangeU2, null), 3, null);
                }
            }
        }
    }
}
