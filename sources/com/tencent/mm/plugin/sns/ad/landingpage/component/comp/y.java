package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.animation.Animator;
import com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeRandomEncoreView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class y extends cv3.f {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b0 f153259e;

    public y(b0 b0Var) {
        this.f153259e = b0Var;
    }

    @Override // cv3.f, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent$2");
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        ShakeRandomEncoreView shakeRandomEncoreView = this.f153259e.f153028v;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        shakeRandomEncoreView.setVisibility(4);
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent$2");
    }
}
