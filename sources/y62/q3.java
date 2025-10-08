package y62;

import com.tencent.mm.R;
import wq4.ng1;

/* loaded from: classes.dex */
public final class q3 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ u3 f431514d;

    public q3(u3 u3Var) {
        this.f431514d = u3Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        oh5.f0 f0Var;
        ng1 ng1Var = (ng1) obj;
        if (ng1Var != null) {
            u3 u3Var = this.f431514d;
            u3Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSubscribeNextLiveGuideController", "showBubble: show msgType=" + ng1Var.getInteger(0) + ", guideTitle=" + ng1Var.getString(3) + ", guideBtnText=" + ng1Var.getString(4), null);
            String string = ng1Var.getString(4);
            String string2 = string == null || string.length() == 0 ? com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.ney) : ng1Var.getString(4);
            if (u3Var.A3() != null) {
                u3Var.W3(u3Var);
                u3Var.b4(1);
                u3Var.U3(new r3(u3Var));
                u3Var.X3(new u7(ng1Var.getString(3), null, string2, null, 0, 0, 48, null));
                kotlinx.coroutines.q2 q2Var = u3Var.f431879q;
                if (q2Var != null) {
                    kotlinx.coroutines.o2.a(q2Var, null, 1, null);
                }
                Long lValueOf = Long.valueOf(ng1Var.getInteger(1));
                if (!(lValueOf.longValue() > 0)) {
                    lValueOf = null;
                }
                if (lValueOf != null) {
                    u3Var.a4(lValueOf.longValue(), "init default");
                }
                u3Var.T3(new t3(u3Var, new kotlin.jvm.internal.c0(), ng1Var, string2));
            }
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSubscribeNextLiveGuideController", "observe: post null", null);
        }
    }
}
