package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class e2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g2 f153067d;

    public e2(g2 g2Var) {
        this.f153067d = g2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent$startWishGiftReqCardAnim$2$onAnimationStart$1");
        SnsMethodCalculate.markStartTimeMs("access$getMAnimView$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        g2 g2Var = this.f153067d;
        ImageView imageView = g2Var.B;
        SnsMethodCalculate.markEndTimeMs("access$getMAnimView$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        if (imageView == null) {
            kotlin.jvm.internal.o.o("mAnimView");
            throw null;
        }
        er3.a.c();
        imageView.setVisibility(8);
        imageView.setAlpha(0.0f);
        SnsMethodCalculate.markStartTimeMs("access$getMCenterCompContainer$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        FrameLayout frameLayout = g2Var.f153102z;
        SnsMethodCalculate.markEndTimeMs("access$getMCenterCompContainer$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        if (frameLayout == null) {
            kotlin.jvm.internal.o.o("mCenterCompContainer");
            throw null;
        }
        er3.a.k();
        frameLayout.setVisibility(0);
        frameLayout.setAlpha(1.0f);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent$startWishGiftReqCardAnim$2$onAnimationStart$1");
    }
}
