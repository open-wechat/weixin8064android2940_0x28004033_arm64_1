package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class e0 implements tt3.b {
    @Override // tt3.b
    public Bundle a(ut3.b bVar, Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onServerCall", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnComp$OnAcquiringFinderLivingNoticeStatus");
        Bundle bundle2 = new Bundle();
        String strK = com.tencent.mm.sdk.platformtools.c2.k(bundle, "sns_id");
        String strK2 = com.tencent.mm.sdk.platformtools.c2.k(bundle, "finderUsername");
        String strK3 = com.tencent.mm.sdk.platformtools.c2.k(bundle, "finderLiveNoticeId");
        if (!TextUtils.isEmpty(strK)) {
            bundle2.putInt("status", com.tencent.mm.plugin.sns.ad.widget.living.i0.c(strK, 1));
            fr3.h.c(strK, strK2, strK3, new d0(this, strK, bVar));
        }
        SnsMethodCalculate.markEndTimeMs("onServerCall", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnComp$OnAcquiringFinderLivingNoticeStatus");
        return bundle2;
    }
}
