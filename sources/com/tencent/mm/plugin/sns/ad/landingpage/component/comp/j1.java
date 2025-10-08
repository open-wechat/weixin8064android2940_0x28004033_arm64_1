package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class j1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdLandingHBCardComponent f153127d;

    public j1(AdLandingHBCardComponent adLandingHBCardComponent) {
        this.f153127d = adLandingHBCardComponent;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        String str2;
        qr3.c cVar;
        AdLandingHBCardComponent adLandingHBCardComponent;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent$5");
        AdLandingHBCardComponent adLandingHBCardComponent2 = this.f153127d;
        adLandingHBCardComponent2.getClass();
        SnsMethodCalculate.markStartTimeMs("startDoubleCardDisappearAnim", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        if (adLandingHBCardComponent2.f153007w != 3 || adLandingHBCardComponent2.f153004t == null || (cVar = adLandingHBCardComponent2.f153003s) == null) {
            str = "run";
            str2 = "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent$5";
        } else {
            cVar.e();
            View view = adLandingHBCardComponent2.f153003s.f339380c;
            View view2 = adLandingHBCardComponent2.f153004t.f339380c;
            SnsMethodCalculate.markStartTimeMs("doDoubleCardDisappearAnim", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
            if (view == null || view2 == null) {
                str = "run";
                str2 = "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent$5";
                adLandingHBCardComponent = adLandingHBCardComponent2;
                SnsMethodCalculate.markEndTimeMs("doDoubleCardDisappearAnim", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("AdLandingHBCardComponent", "doDoubleCardDisappearAnim", null);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", 0.0f, -is4.a.b(adLandingHBCardComponent2.f155306d, 300));
                objectAnimatorOfFloat.setDuration(500L);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat2.setDuration(500L);
                objectAnimatorOfFloat2.addListener(new f1(adLandingHBCardComponent2, view));
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view2, "scaleX", 1.0f, 1.05f);
                objectAnimatorOfFloat3.setDuration(250L);
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view2, "scaleY", 1.0f, 1.05f);
                objectAnimatorOfFloat4.setDuration(250L);
                ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view2, "scaleX", 1.05f, 1.0f);
                str = "run";
                str2 = "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent$5";
                objectAnimatorOfFloat5.setDuration(250L);
                ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view2, "scaleY", 1.05f, 1.0f);
                objectAnimatorOfFloat6.setDuration(250L);
                ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(view2, "Rotation", 5.0f, 0.0f);
                adLandingHBCardComponent = adLandingHBCardComponent2;
                objectAnimatorOfFloat7.setDuration(500L);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat7);
                animatorSet.play(objectAnimatorOfFloat3).with(objectAnimatorOfFloat4);
                animatorSet.play(objectAnimatorOfFloat5).with(objectAnimatorOfFloat6);
                animatorSet.play(objectAnimatorOfFloat5).after(objectAnimatorOfFloat3);
                animatorSet.start();
                SnsMethodCalculate.markEndTimeMs("doDoubleCardDisappearAnim", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
            }
            adLandingHBCardComponent.C.e(2, true);
        }
        SnsMethodCalculate.markEndTimeMs("startDoubleCardDisappearAnim", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
        SnsMethodCalculate.markEndTimeMs(str, str2);
    }
}
