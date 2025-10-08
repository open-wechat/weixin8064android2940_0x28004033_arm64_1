package com.tencent.mm.plugin.finder.feed;

import android.animation.Animator;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import java.util.HashMap;
import wq4.g40;
import wq4.h40;

/* loaded from: classes9.dex */
public final class ye implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ze f105283d;

    public ye(ze zeVar) {
        this.f105283d = zeVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        String string;
        String string2;
        kotlin.jvm.internal.o.g(animation, "animation");
        ze zeVar = this.f105283d;
        RoundCornerRelativeLayout roundCornerRelativeLayout = zeVar.I;
        if (roundCornerRelativeLayout == null) {
            kotlin.jvm.internal.o.o("bottomAreaJumpGroup");
            throw null;
        }
        roundCornerRelativeLayout.setTranslationY(0.0f);
        HashMap map = new HashMap();
        map.put("page_id", "1003");
        g40 g40Var = zeVar.U;
        String str = "";
        if (g40Var == null || (string = g40Var.getString(0)) == null) {
            string = "";
        }
        map.put("resource_id", string);
        h40 h40Var = zeVar.T;
        if (h40Var != null && (string2 = h40Var.getString(0)) != null) {
            str = string2;
        }
        map.put("activityId", str);
        map.put("enter_sence", zeVar.P);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa.w4((pp2.qa) mVarC, yc2.r1.K1, map, zeVar.Z, "311", null, null, false, 112, null);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        RoundCornerRelativeLayout roundCornerRelativeLayout = this.f105283d.I;
        if (roundCornerRelativeLayout != null) {
            roundCornerRelativeLayout.setVisibility(0);
        } else {
            kotlin.jvm.internal.o.o("bottomAreaJumpGroup");
            throw null;
        }
    }
}
