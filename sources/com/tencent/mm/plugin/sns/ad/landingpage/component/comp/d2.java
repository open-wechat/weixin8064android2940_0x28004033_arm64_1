package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.animation.Animator;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class d2 extends cv3.f {

    /* renamed from: e */
    public final /* synthetic */ g2 f153055e;

    /* renamed from: f */
    public final /* synthetic */ boolean f153056f;

    public d2(g2 g2Var, boolean z16) {
        this.f153055e = g2Var;
        this.f153056f = z16;
    }

    @Override // cv3.f, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent$startReqCardAnim$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        SnsMethodCalculate.markStartTimeMs("access$getMAnimView$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        g2 g2Var = this.f153055e;
        ImageView imageView = g2Var.B;
        SnsMethodCalculate.markEndTimeMs("access$getMAnimView$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        if (imageView == null) {
            kotlin.jvm.internal.o.o("mAnimView");
            throw null;
        }
        imageView.setAlpha(0.0f);
        SnsMethodCalculate.markStartTimeMs("access$getMAnimView$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        ImageView imageView2 = g2Var.B;
        SnsMethodCalculate.markEndTimeMs("access$getMAnimView$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        if (imageView2 == null) {
            kotlin.jvm.internal.o.o("mAnimView");
            throw null;
        }
        imageView2.setVisibility(4);
        if (this.f153056f) {
            g2Var.T();
        }
        SnsMethodCalculate.markStartTimeMs("access$isAutoJumpH5", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        SnsMethodCalculate.markStartTimeMs("isAutoJumpH5", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        boolean z16 = g2Var.T;
        SnsMethodCalculate.markEndTimeMs("isAutoJumpH5", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        SnsMethodCalculate.markEndTimeMs("access$isAutoJumpH5", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        if (z16) {
            SnsMethodCalculate.markStartTimeMs("access$showH5Content", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
            g2Var.m0(false);
            SnsMethodCalculate.markEndTimeMs("access$showH5Content", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
            nx3.n0 n0VarS = g2Var.s();
            SnsMethodCalculate.markStartTimeMs("access$getMCurrentShowCardId$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
            String str = g2Var.Q;
            SnsMethodCalculate.markEndTimeMs("access$getMCurrentShowCardId$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
            g2Var.h0(n0VarS, str, 2);
        } else {
            SnsMethodCalculate.markStartTimeMs("access$showCardContent", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
            g2Var.l0(false);
            SnsMethodCalculate.markEndTimeMs("access$showCardContent", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent$startReqCardAnim$1");
    }
}
