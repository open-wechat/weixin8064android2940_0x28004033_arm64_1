package vr;

import android.app.Activity;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public interface c2 extends bv4.m {
    static void vh(c2 c2Var, p35.j jVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: show");
        }
        if ((i16 & 1) != 0) {
            jVar = null;
        }
        a15.a1 a1Var = (a15.a1) c2Var;
        a1Var.getClass();
        String str = a15.a1.f577r;
        m2.j(str, "show", null);
        Activity activityAa = a1Var.aa();
        if (activityAa == null) {
            m2.e(str, "initImageBottomSheet, getTopActivity failed", null);
        } else {
            if (jVar == null) {
                p35.j jVar2 = a1Var.f587o;
                jVar = jVar2 != null ? new a15.m0(jVar2, a1Var) : new a15.n0(a1Var);
            }
            p35.h hVar = new p35.h(activityAa, 0, false, new com.tencent.mm.ui.widget.dialog.j1(false), jVar);
            a1Var.f580e = hVar;
            hVar.L1 = true;
            ((com.tencent.mm.pluginsdk.forward.m) a1Var.f588p).ga(activityAa, hVar, 1, null, new a15.g0(hVar, activityAa, jVar, a1Var));
            hVar.f198461i = new a15.h0(activityAa);
            hVar.f198463m = new a15.i0(activityAa);
            hVar.f198469q = new a15.j0(hVar, a1Var, jVar, activityAa);
            hVar.f198475t = new a15.k0(hVar, a1Var, jVar, activityAa);
            hVar.A = new a15.l0(hVar, a1Var);
        }
        p35.h hVar2 = a1Var.f580e;
        if (hVar2 != null) {
            hVar2.u();
        }
    }
}
