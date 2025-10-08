package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class y1 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ g2 f153262d;

    /* renamed from: e */
    public final /* synthetic */ boolean f153263e;

    /* renamed from: f */
    public final /* synthetic */ boolean f153264f;

    public y1(g2 g2Var, boolean z16, boolean z17) {
        this.f153262d = g2Var;
        this.f153263e = z16;
        this.f153264f = z17;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent$showCardContent$anim$1$1");
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        SnsMethodCalculate.markStartTimeMs("access$getMTopTitleView$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        g2 g2Var = this.f153262d;
        TextView textView = g2Var.f153097v;
        SnsMethodCalculate.markEndTimeMs("access$getMTopTitleView$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        if (textView == null) {
            kotlin.jvm.internal.o.o("mTopTitleView");
            throw null;
        }
        textView.setAlpha(fFloatValue);
        SnsMethodCalculate.markStartTimeMs("access$getMTitleView$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        TextView textView2 = g2Var.f153098w;
        SnsMethodCalculate.markEndTimeMs("access$getMTitleView$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("mTitleView");
            throw null;
        }
        textView2.setAlpha(fFloatValue);
        SnsMethodCalculate.markStartTimeMs("access$getMDescView$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        TextView textView3 = g2Var.f153099x;
        SnsMethodCalculate.markEndTimeMs("access$getMDescView$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        if (textView3 == null) {
            kotlin.jvm.internal.o.o("mDescView");
            throw null;
        }
        textView3.setAlpha(fFloatValue);
        SnsMethodCalculate.markStartTimeMs("access$getMBtnCompContainer$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        FrameLayout frameLayout = g2Var.A;
        SnsMethodCalculate.markEndTimeMs("access$getMBtnCompContainer$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        if (frameLayout == null) {
            kotlin.jvm.internal.o.o("mBtnCompContainer");
            throw null;
        }
        frameLayout.setAlpha(fFloatValue);
        SnsMethodCalculate.markStartTimeMs("access$getMBulletCommentContainer$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        FrameLayout frameLayout2 = g2Var.F;
        SnsMethodCalculate.markEndTimeMs("access$getMBulletCommentContainer$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        if (frameLayout2 != null) {
            frameLayout2.setAlpha(fFloatValue);
        }
        if (!this.f153263e) {
            SnsMethodCalculate.markStartTimeMs("access$getMCenterCompContainer$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
            FrameLayout frameLayout3 = g2Var.f153102z;
            SnsMethodCalculate.markEndTimeMs("access$getMCenterCompContainer$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
            if (frameLayout3 == null) {
                kotlin.jvm.internal.o.o("mCenterCompContainer");
                throw null;
            }
            frameLayout3.setAlpha(fFloatValue);
        }
        if (this.f153264f) {
            SnsMethodCalculate.markStartTimeMs("access$getMBgView$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
            ImageView imageView = g2Var.f153096u;
            SnsMethodCalculate.markEndTimeMs("access$getMBgView$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
            if (imageView == null) {
                kotlin.jvm.internal.o.o("mBgView");
                throw null;
            }
            imageView.setAlpha(fFloatValue);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent$showCardContent$anim$1$1");
    }
}
