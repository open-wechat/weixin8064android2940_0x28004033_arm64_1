package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import wq4.e41;
import wq4.nh4;

/* loaded from: classes2.dex */
public final class jc implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ kc f116993d;

    /* renamed from: e */
    public final /* synthetic */ e41 f116994e;

    public jc(kc kcVar, e41 e41Var) {
        this.f116993d = kcVar;
        this.f116994e = e41Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/uic/FinderProfilePostBannerUIC$refreshPostBanner$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kc kcVar = this.f116993d;
        kcVar.getClass();
        e41 e41Var = this.f116994e;
        int integer = e41Var.getInteger(1);
        int i17 = 0;
        String strT = null;
        if (integer == 1) {
            i17 = 63;
            i16 = 0;
        } else if (integer != 2) {
            i16 = 0;
        } else {
            nh4 nh4Var = (nh4) e41Var.getCustom(8);
            strT = ah0.v.t(nh4Var != null ? nh4Var.getLong(1) : 0L);
            i17 = 66;
            i16 = 9;
        }
        rj2.e eVar = new rj2.e(1, i17, 1);
        eVar.f346560n = i16;
        eVar.f346561o = strT;
        bv4.m mVarC = bv4.n0.c(w00.e.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        w00.e.Hc((w00.e) mVarC, kcVar.getContext(), eVar, null, 4, null);
        ConstraintLayout finderProfilePostBanner = kcVar.B3().V;
        kotlin.jvm.internal.o.f(finderProfilePostBanner, "finderProfilePostBanner");
        int integer2 = e41Var.getInteger(1);
        nh4 nh4Var2 = (nh4) e41Var.getCustom(8);
        kcVar.D3(finderProfilePostBanner, "view_clk", integer2, nh4Var2 != null ? nh4Var2.getLong(7) : 0L, 2);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/uic/FinderProfilePostBannerUIC$refreshPostBanner$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
