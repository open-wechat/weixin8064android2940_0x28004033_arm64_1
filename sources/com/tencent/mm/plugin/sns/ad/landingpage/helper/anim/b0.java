package com.tencent.mm.plugin.sns.ad.landingpage.helper.anim;

import android.animation.ObjectAnimator;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class b0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i0 f153357d;

    public b0(i0 i0Var) {
        this.f153357d = i0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$4");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f153357d.f153388l, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.addListener(new a0(this));
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.start();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$4");
    }
}
