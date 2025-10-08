package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import uu3.p4;

/* loaded from: classes4.dex */
public final class b2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g2 f153034d;

    public b2(g2 g2Var) {
        this.f153034d = g2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String str2 = "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent$showReqCardAnim$1";
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent$showReqCardAnim$1");
        SnsMethodCalculate.markStartTimeMs("access$startBackgroundAnim", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        g2 g2Var = this.f153034d;
        g2Var.getClass();
        SnsMethodCalculate.markStartTimeMs("startBackgroundAnim", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        ImageView imageView = g2Var.f153096u;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("mBgView");
            throw null;
        }
        imageView.setVisibility(0);
        ImageView imageView2 = g2Var.f153096u;
        if (imageView2 == null) {
            kotlin.jvm.internal.o.o("mBgView");
            throw null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView2, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setInterpolator(g2Var.Y());
        objectAnimatorOfFloat.setDuration(250L);
        objectAnimatorOfFloat.start();
        SnsMethodCalculate.markEndTimeMs("startBackgroundAnim", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        SnsMethodCalculate.markEndTimeMs("access$startBackgroundAnim", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        SnsMethodCalculate.markStartTimeMs("access$getMCompInfo$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        js3.u uVar = g2Var.f153094s;
        SnsMethodCalculate.markEndTimeMs("access$getMCompInfo$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        if (uVar.d().b()) {
            SnsMethodCalculate.markStartTimeMs("access$startPreAnim", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
            g2Var.getClass();
            SnsMethodCalculate.markStartTimeMs("startPreAnim", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingHalfEggCardComponent", "startPreAnim", null);
            ImageView imageView3 = g2Var.C;
            if (imageView3 == null) {
                kotlin.jvm.internal.o.o("mPreAnimImageView");
                throw null;
            }
            imageView3.setVisibility(0);
            TextView textView = g2Var.D;
            if (textView == null) {
                kotlin.jvm.internal.o.o("mPreAnimTitleTextView");
                throw null;
            }
            textView.setVisibility(0);
            TextView textView2 = g2Var.E;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("mPreAnimSubTitleTextView");
                throw null;
            }
            textView2.setVisibility(0);
            TextView textView3 = g2Var.D;
            if (textView3 == null) {
                kotlin.jvm.internal.o.o("mPreAnimTitleTextView");
                throw null;
            }
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView3, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat2.setInterpolator(g2Var.Z());
            objectAnimatorOfFloat2.setDuration(500L);
            TextView textView4 = g2Var.E;
            if (textView4 == null) {
                kotlin.jvm.internal.o.o("mPreAnimSubTitleTextView");
                throw null;
            }
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(textView4, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat3.setInterpolator(g2Var.Z());
            objectAnimatorOfFloat3.setDuration(500L);
            float fB0 = g2Var.b0(20.0f);
            float fB02 = g2Var.b0(100.0f);
            TextView textView5 = g2Var.D;
            if (textView5 == null) {
                kotlin.jvm.internal.o.o("mPreAnimTitleTextView");
                throw null;
            }
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(textView5, "translationY", fB0, 0.0f);
            objectAnimatorOfFloat4.setInterpolator(g2Var.Z());
            objectAnimatorOfFloat4.setDuration(500L);
            TextView textView6 = g2Var.E;
            if (textView6 == null) {
                kotlin.jvm.internal.o.o("mPreAnimSubTitleTextView");
                throw null;
            }
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(textView6, "translationY", fB0, 0.0f);
            objectAnimatorOfFloat5.setInterpolator(g2Var.Z());
            objectAnimatorOfFloat5.setDuration(500L);
            ImageView imageView4 = g2Var.C;
            if (imageView4 == null) {
                kotlin.jvm.internal.o.o("mPreAnimImageView");
                throw null;
            }
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(imageView4, "translationY", fB02, 0.0f);
            objectAnimatorOfFloat6.setInterpolator(g2Var.Z());
            objectAnimatorOfFloat6.setDuration(1000L);
            ImageView imageView5 = g2Var.C;
            if (imageView5 == null) {
                kotlin.jvm.internal.o.o("mPreAnimImageView");
                throw null;
            }
            ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(imageView5, "scaleX", 0.6756757f, 1.0f);
            objectAnimatorOfFloat7.setInterpolator(g2Var.Z());
            objectAnimatorOfFloat7.setDuration(1000L);
            ImageView imageView6 = g2Var.C;
            if (imageView6 == null) {
                kotlin.jvm.internal.o.o("mPreAnimImageView");
                throw null;
            }
            ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(imageView6, "scaleY", 0.6756757f, 1.0f);
            objectAnimatorOfFloat8.setInterpolator(g2Var.Z());
            objectAnimatorOfFloat8.setDuration(1000L);
            ImageView imageView7 = g2Var.C;
            if (imageView7 == null) {
                kotlin.jvm.internal.o.o("mPreAnimImageView");
                throw null;
            }
            ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(imageView7, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat9.setInterpolator(g2Var.Z());
            objectAnimatorOfFloat9.setDuration(750L);
            float fB03 = g2Var.b0(30.0f);
            float fB04 = g2Var.b0(50.0f);
            ImageView imageView8 = g2Var.C;
            if (imageView8 == null) {
                kotlin.jvm.internal.o.o("mPreAnimImageView");
                throw null;
            }
            ObjectAnimator objectAnimatorOfFloat10 = ObjectAnimator.ofFloat(imageView8, "translationY", 0.0f, fB03);
            p4 p4Var = p4.f375976a;
            objectAnimatorOfFloat10.setInterpolator(p4Var.e());
            objectAnimatorOfFloat10.setDuration(500L);
            objectAnimatorOfFloat10.setStartDelay(1000L);
            ImageView imageView9 = g2Var.C;
            if (imageView9 == null) {
                kotlin.jvm.internal.o.o("mPreAnimImageView");
                throw null;
            }
            ObjectAnimator objectAnimatorOfFloat11 = ObjectAnimator.ofFloat(imageView9, "translationY", fB03, -fB04);
            objectAnimatorOfFloat11.setInterpolator(p4Var.e());
            objectAnimatorOfFloat11.setDuration(250L);
            objectAnimatorOfFloat11.setStartDelay(1500L);
            ImageView imageView10 = g2Var.C;
            if (imageView10 == null) {
                kotlin.jvm.internal.o.o("mPreAnimImageView");
                throw null;
            }
            ObjectAnimator objectAnimatorOfFloat12 = ObjectAnimator.ofFloat(imageView10, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat12.setInterpolator(g2Var.a0());
            objectAnimatorOfFloat12.setDuration(250L);
            objectAnimatorOfFloat12.setStartDelay(1500L);
            TextView textView7 = g2Var.D;
            if (textView7 == null) {
                kotlin.jvm.internal.o.o("mPreAnimTitleTextView");
                throw null;
            }
            ObjectAnimator objectAnimatorOfFloat13 = ObjectAnimator.ofFloat(textView7, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat13.setInterpolator(g2Var.a0());
            objectAnimatorOfFloat13.setDuration(250L);
            objectAnimatorOfFloat13.setStartDelay(1500L);
            TextView textView8 = g2Var.E;
            if (textView8 == null) {
                kotlin.jvm.internal.o.o("mPreAnimSubTitleTextView");
                throw null;
            }
            ObjectAnimator objectAnimatorOfFloat14 = ObjectAnimator.ofFloat(textView8, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat14.setInterpolator(g2Var.a0());
            objectAnimatorOfFloat14.setDuration(250L);
            objectAnimatorOfFloat14.setStartDelay(1500L);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5, objectAnimatorOfFloat9, objectAnimatorOfFloat6, objectAnimatorOfFloat7, objectAnimatorOfFloat8, objectAnimatorOfFloat9, objectAnimatorOfFloat10, objectAnimatorOfFloat11, objectAnimatorOfFloat12, objectAnimatorOfFloat13, objectAnimatorOfFloat14);
            animatorSet.start();
            objectAnimatorOfFloat14.addListener(new c2(g2Var));
            SnsMethodCalculate.markEndTimeMs("startPreAnim", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
            SnsMethodCalculate.markEndTimeMs("access$startPreAnim", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
            str = "run";
            str2 = "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent$showReqCardAnim$1";
        } else {
            g2.P(g2Var, true);
            str = "run";
        }
        SnsMethodCalculate.markEndTimeMs(str, str2);
    }
}
