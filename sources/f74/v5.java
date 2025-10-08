package f74;

import gf5.ad0;
import gf5.cb0;
import gf5.jx;
import gf5.kb0;
import gf5.tc0;
import gf5.vc0;
import gf5.yc0;
import java.util.LinkedList;
import vj.i9;

/* loaded from: classes9.dex */
public final class v5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ tc0 f227063d;

    public v5(tc0 tc0Var) {
        this.f227063d = tc0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kb0 kb0VarB;
        yc0 yc0VarC;
        LinkedList linkedList;
        yc0 yc0VarC2;
        cb0 cb0VarB;
        k8 k8Var = (k8) ((i9) bv4.n0.c(i9.class));
        do5.j jVarNa = k8Var.Na();
        jx jxVarB = null;
        ad0 ad0VarJ0 = jVarNa != null ? ((do5.k) jVarNa).j0() : null;
        if (ad0VarJ0 == null || (kb0VarB = ad0VarJ0.b()) == null) {
            kb0VarB = (ad0VarJ0 == null || (yc0VarC = ad0VarJ0.c()) == null || (linkedList = yc0VarC.f246371g) == null) ? null : (kb0) ph5.n0.X(linkedList);
            if (kb0VarB == null) {
                return;
            }
        }
        kb0 kb0Var = kb0VarB;
        if (ad0VarJ0 != null && (yc0VarC2 = ad0VarJ0.c()) != null && (cb0VarB = yc0VarC2.b()) != null) {
            jxVarB = cb0VarB.b();
        }
        jx jxVar = jxVarB;
        b94.l3 l3VarIa = k8Var.Ia();
        if (l3VarIa != null) {
            ((b94.n3) l3VarIa).j0(this.f227063d, vc0.TingScene_Minimization, kb0Var, jxVar, null);
        }
    }
}
