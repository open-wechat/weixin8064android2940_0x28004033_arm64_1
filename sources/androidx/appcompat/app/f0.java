package androidx.appcompat.app;

import android.view.Window;

/* loaded from: classes12.dex */
public final class f0 implements l0.f0 {

    /* renamed from: d */
    public final /* synthetic */ g0 f4957d;

    public f0(g0 g0Var) {
        this.f4957d = g0Var;
    }

    @Override // l0.f0
    public void a(l0.r rVar, boolean z16) {
        e0 e0Var;
        l0.r rVarK = rVar.k();
        int i16 = 0;
        boolean z17 = rVarK != rVar;
        if (z17) {
            rVar = rVarK;
        }
        g0 g0Var = this.f4957d;
        e0[] e0VarArr = g0Var.f4961J;
        int length = e0VarArr != null ? e0VarArr.length : 0;
        while (true) {
            if (i16 < length) {
                e0Var = e0VarArr[i16];
                if (e0Var != null && e0Var.f4946h == rVar) {
                    break;
                } else {
                    i16++;
                }
            } else {
                e0Var = null;
                break;
            }
        }
        if (e0Var != null) {
            if (!z17) {
                g0Var.l(e0Var, z16);
            } else {
                g0Var.j(e0Var.f4939a, e0Var, rVarK);
                g0Var.l(e0Var, true);
            }
        }
    }

    @Override // l0.f0
    public boolean d(l0.r rVar) {
        Window.Callback callbackR;
        if (rVar != null) {
            return true;
        }
        g0 g0Var = this.f4957d;
        if (!g0Var.D || (callbackR = g0Var.r()) == null || g0Var.M) {
            return true;
        }
        callbackR.onMenuOpened(108, rVar);
        return true;
    }
}
