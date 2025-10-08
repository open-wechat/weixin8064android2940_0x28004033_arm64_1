package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.content.Context;
import android.view.ViewGroup;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class c0 extends com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z2 {
    public final js3.h B;

    public c0(Context context, js3.h hVar, ViewGroup viewGroup) {
        super(context, hVar, viewGroup);
        this.B = hVar;
        this.f155650t.b("finderExportId", hVar.f283959s1);
        this.f155650t.b("finderUsername", hVar.f283961u1);
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z2
    public void S() {
        SnsMethodCalculate.markStartTimeMs("doBtnClick", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderFeedsBtnComp");
        try {
            String strO = s().o();
            String strK = s().k();
            int iL = s().l();
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingFinderFeedsBtnComp", "doBtnClick, uxInfo = " + strO + ", snsId = " + strK + ", source = " + iL, null);
            AdLandingPagesProxy adLandingPagesProxy = AdLandingPagesProxy.getInstance();
            js3.h hVar = this.B;
            adLandingPagesProxy.doJumpToFinderFeedsDetailUI(hVar.f283961u1, hVar.f283960t1, hVar.f283959s1, strO, strK, iL, 5);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingFinderFeedsBtnComp", "doBtnClick, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("doBtnClick", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderFeedsBtnComp");
    }
}
