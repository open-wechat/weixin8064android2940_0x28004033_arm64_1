package com.tencent.mm.plugin.sns.ad.landingpage.helper.anim;

import android.animation.ObjectAnimator;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f153361d;

    public d0(i0 i0Var) {
        this.f153361d = i0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$6");
        i0 i0Var = this.f153361d;
        if (!i0.r(i0Var)) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(i0.b(i0Var), "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(200L);
            objectAnimatorOfFloat.start();
        }
        i0.s(i0Var).e();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$6");
    }
}
