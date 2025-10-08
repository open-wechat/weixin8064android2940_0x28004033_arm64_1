package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class k0 implements tt3.b {
    @Override // tt3.b
    public Bundle a(ut3.b bVar, Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onServerCall", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp$OnAcquiringFinderLivingNoticeStatus");
        String strK = com.tencent.mm.sdk.platformtools.c2.k(bundle, "sns_id");
        String strK2 = com.tencent.mm.sdk.platformtools.c2.k(bundle, "finderUsername");
        String strK3 = com.tencent.mm.sdk.platformtools.c2.k(bundle, "finderLiveNoticeId");
        if (!TextUtils.isEmpty(strK)) {
            com.tencent.mm.sdk.platformtools.m2.j("SnsAd.AdLandingFinderLivingNoticeBtnMutiComp", "OnAcquiringFinderLivingNoticeStatus start, snsId is " + strK + ", finderUsername is " + strK2 + ", finderLiveNoticeId is " + strK3, null);
            fr3.h.c(strK, strK2, strK3, new j0(this, strK, bVar));
        }
        SnsMethodCalculate.markEndTimeMs("onServerCall", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp$OnAcquiringFinderLivingNoticeStatus");
        return null;
    }
}
