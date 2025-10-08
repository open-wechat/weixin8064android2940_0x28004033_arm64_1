package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.animation.Animator;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class q3 extends cv3.f {

    /* renamed from: e */
    public final /* synthetic */ r3 f153198e;

    public q3(r3 r3Var) {
        this.f153198e = r3Var;
    }

    @Override // cv3.f, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp$setVisibility$animator$1$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        rd5.u0 u0Var = rd5.t0.f344539d;
        p3 p3Var = new p3(this.f153198e);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(p3Var, 750L, false);
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp$setVisibility$animator$1$1");
    }
}
