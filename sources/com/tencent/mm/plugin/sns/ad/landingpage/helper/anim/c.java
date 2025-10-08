package com.tencent.mm.plugin.sns.ad.landingpage.helper.anim;

import android.animation.Animator;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class c extends cv3.f {

    /* renamed from: e */
    public final /* synthetic */ e f153358e;

    public c(e eVar) {
        this.f153358e = eVar;
    }

    @Override // cv3.f, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$11$1");
        i0 i0Var = this.f153358e.f153363b;
        rj.j jVar = i0.V;
        SnsMethodCalculate.markStartTimeMs("access$2100", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        i0Var.S(true);
        SnsMethodCalculate.markEndTimeMs("access$2100", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$11$1");
    }
}
