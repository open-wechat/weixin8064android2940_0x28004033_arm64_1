package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.content.Context;
import android.view.ViewGroup;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class p0 extends com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z2 {
    public final js3.g B;

    public p0(Context context, js3.g gVar, ViewGroup viewGroup) {
        super(context, gVar, viewGroup);
        this.B = gVar;
        this.f155650t.b("finderUsername", gVar.f283958s1);
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z2
    public void S() {
        SnsMethodCalculate.markStartTimeMs("doBtnClick", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderProfileBtnComp");
        try {
            String strO = s().o();
            String strK = s().k();
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingFinderProfileBtnComp", "doBtnClick, uxInfo=" + strO + ", snsId=" + strK, null);
            AdLandingPagesProxy.getInstance().doJumpToFinderProfileUI(this.f155306d, this.B.f283958s1, strO, strK, 5);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingFinderProfileBtnComp", "doBtnClick, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("doBtnClick", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderProfileBtnComp");
    }
}
