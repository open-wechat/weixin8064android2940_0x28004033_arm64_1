package com.tencent.mm.plugin.sns.ad.landingpage.helper.anim;

import android.animation.Animator;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class d extends cv3.f {

    /* renamed from: e */
    public final /* synthetic */ e f153360e;

    public d(e eVar) {
        this.f153360e = eVar;
    }

    @Override // cv3.f, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$11$2");
        i0.p(this.f153360e.f153363b).L();
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$11$2");
    }
}
