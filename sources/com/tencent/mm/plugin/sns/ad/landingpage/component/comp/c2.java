package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import uu3.p4;

/* loaded from: classes4.dex */
public final class c2 extends cv3.f {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g2 f153048e;

    public c2(g2 g2Var) {
        this.f153048e = g2Var;
    }

    @Override // cv3.f, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        String str;
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent$startPreAnim$2");
        kotlin.jvm.internal.o.g(animation, "animation");
        g2 g2Var = this.f153048e;
        g2Var.T();
        SnsMethodCalculate.markStartTimeMs("access$isDoSideRotateAnim", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        SnsMethodCalculate.markStartTimeMs("isDoSideRotateAnim", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        boolean z16 = g2Var.U;
        SnsMethodCalculate.markEndTimeMs("isDoSideRotateAnim", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        SnsMethodCalculate.markEndTimeMs("access$isDoSideRotateAnim", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        if (z16) {
            SnsMethodCalculate.markStartTimeMs("access$startWishGiftReqCardAnim", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
            SnsMethodCalculate.markStartTimeMs("startWishGiftReqCardAnim", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingHalfEggCardComponent", "startWishGiftReqCardAnim", null);
            ImageView imageView = g2Var.B;
            if (imageView == null) {
                kotlin.jvm.internal.o.o("mAnimView");
                throw null;
            }
            imageView.setVisibility(0);
            ImageView imageView2 = g2Var.B;
            if (imageView2 == null) {
                kotlin.jvm.internal.o.o("mAnimView");
                throw null;
            }
            imageView2.setAlpha(1.0f);
            float f16 = g2Var.f155306d.getResources().getDisplayMetrics().density * (-4000);
            ImageView imageView3 = g2Var.B;
            if (imageView3 == null) {
                kotlin.jvm.internal.o.o("mAnimView");
                throw null;
            }
            imageView3.setCameraDistance(f16);
            FrameLayout frameLayout = g2Var.f153102z;
            if (frameLayout == null) {
                kotlin.jvm.internal.o.o("mCenterCompContainer");
                throw null;
            }
            frameLayout.setCameraDistance(f16);
            ImageView imageView4 = g2Var.B;
            if (imageView4 == null) {
                kotlin.jvm.internal.o.o("mAnimView");
                throw null;
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView4, "translationY", g2Var.b0(520.0f), 0.0f);
            SnsMethodCalculate.markStartTimeMs("getWishGiftRotateAnimInterpolator", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
            PathInterpolator pathInterpolator = new PathInterpolator(0.25f, 0.11f, 0.0f, 1.0f);
            SnsMethodCalculate.markEndTimeMs("getWishGiftRotateAnimInterpolator", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
            objectAnimatorOfFloat.setInterpolator(pathInterpolator);
            objectAnimatorOfFloat.setDuration(1500L);
            ImageView imageView5 = g2Var.B;
            if (imageView5 == null) {
                kotlin.jvm.internal.o.o("mAnimView");
                throw null;
            }
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView5, "rotationY", -200.0f, 360.0f);
            SnsMethodCalculate.markStartTimeMs("getWishGiftRotateAnimInterpolator", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
            str = "onAnimationEnd";
            PathInterpolator pathInterpolator2 = new PathInterpolator(0.25f, 0.11f, 0.0f, 1.0f);
            SnsMethodCalculate.markEndTimeMs("getWishGiftRotateAnimInterpolator", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
            objectAnimatorOfFloat2.setInterpolator(pathInterpolator2);
            objectAnimatorOfFloat2.setDuration(1500L);
            ImageView imageView6 = g2Var.B;
            if (imageView6 == null) {
                kotlin.jvm.internal.o.o("mAnimView");
                throw null;
            }
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(imageView6, "rotationY", 360.0f, 540.0f);
            p4 p4Var = p4.f375976a;
            objectAnimatorOfFloat3.setInterpolator(p4Var.e());
            objectAnimatorOfFloat3.setDuration(500L);
            objectAnimatorOfFloat3.setStartDelay(1750L);
            FrameLayout frameLayout2 = g2Var.f153102z;
            if (frameLayout2 == null) {
                kotlin.jvm.internal.o.o("mCenterCompContainer");
                throw null;
            }
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(frameLayout2, "rotationY", 540.0f, 720.0f);
            objectAnimatorOfFloat4.setInterpolator(p4Var.e());
            objectAnimatorOfFloat4.setDuration(500L);
            objectAnimatorOfFloat4.setStartDelay(1750L);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
            animatorSet.start();
            objectAnimatorOfFloat3.addListener(new f2(g2Var));
            SnsMethodCalculate.markEndTimeMs("startWishGiftReqCardAnim", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
            SnsMethodCalculate.markEndTimeMs("access$startWishGiftReqCardAnim", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        } else {
            str = "onAnimationEnd";
            g2.P(g2Var, false);
        }
        SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent$startPreAnim$2");
    }
}
