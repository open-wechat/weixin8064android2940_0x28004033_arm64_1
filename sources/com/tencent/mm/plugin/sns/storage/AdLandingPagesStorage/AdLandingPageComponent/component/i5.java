package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class i5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdLandingPageGetHBCoverBtnComp$2 f155521d;

    public i5(AdLandingPageGetHBCoverBtnComp$2 adLandingPageGetHBCoverBtnComp$2) {
        this.f155521d = adLandingPageGetHBCoverBtnComp$2;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGetHBCoverBtnComp$2$1");
        AdLandingPageGetHBCoverBtnComp$2 adLandingPageGetHBCoverBtnComp$2 = this.f155521d;
        j5 j5Var = adLandingPageGetHBCoverBtnComp$2.f155302d;
        j5Var.f156137v.setText(j5Var.B.f315153s1);
        adLandingPageGetHBCoverBtnComp$2.f155302d.f0();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGetHBCoverBtnComp$2$1");
    }
}
