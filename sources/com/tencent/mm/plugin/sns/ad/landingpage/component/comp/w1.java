package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class w1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ g2 f153246d;

    public w1(g2 g2Var) {
        this.f153246d = g2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent$mVideoPlayTask$1");
        SnsMethodCalculate.markStartTimeMs("access$getMVideoComp$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 a2Var = this.f153246d.H;
        SnsMethodCalculate.markEndTimeMs("access$getMVideoComp$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        e1 e1Var = a2Var instanceof e1 ? (e1) a2Var : null;
        if (e1Var != null) {
            e1Var.H();
            e1Var.G();
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent$mVideoPlayTask$1");
    }
}
