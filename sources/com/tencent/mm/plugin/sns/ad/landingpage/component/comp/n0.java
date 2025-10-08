package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class n0 implements tt3.b {
    @Override // tt3.b
    public Bundle a(ut3.b bVar, Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onServerCall", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp$OnSubscriptionOfFinderLiving");
        String strK = com.tencent.mm.sdk.platformtools.c2.k(bundle, "sns_id");
        String strK2 = com.tencent.mm.sdk.platformtools.c2.k(bundle, "uxInfo");
        String strK3 = com.tencent.mm.sdk.platformtools.c2.k(bundle, "adExtInfo");
        String strK4 = com.tencent.mm.sdk.platformtools.c2.k(bundle, "finderUsername");
        String strK5 = com.tencent.mm.sdk.platformtools.c2.k(bundle, "finderLiveNoticeId");
        com.tencent.mm.sdk.platformtools.m2.j("SnsAd.AdLandingFinderLivingNoticeBtnMutiComp", "OnSubscriptionOfFinderLiving start, snsId is " + strK + ", finderUsername is " + strK4 + ", finderLiveNoticeId is " + strK5, null);
        fr3.h.f(strK, strK4, strK5, new m0(this, strK, strK2, strK3, strK4, strK5, bVar));
        SnsMethodCalculate.markEndTimeMs("onServerCall", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp$OnSubscriptionOfFinderLiving");
        return null;
    }
}
