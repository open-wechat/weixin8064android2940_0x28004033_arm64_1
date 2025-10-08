package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPageRandomPickCardView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class p3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r3 f153195d;

    public p3(r3 r3Var) {
        this.f153195d = r3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp$setVisibility$animator$1$1$onAnimationEnd$1");
        SnsMethodCalculate.markStartTimeMs("access$getMRandomPickCardView$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
        AdLandingPageRandomPickCardView adLandingPageRandomPickCardView = this.f153195d.f153204t;
        SnsMethodCalculate.markEndTimeMs("access$getMRandomPickCardView$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
        if (adLandingPageRandomPickCardView != null) {
            adLandingPageRandomPickCardView.setEnabled(true);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp$setVisibility$animator$1$1$onAnimationEnd$1");
    }
}
