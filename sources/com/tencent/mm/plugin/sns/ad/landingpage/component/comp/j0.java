package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.os.Bundle;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;

/* loaded from: classes4.dex */
public class j0 implements fr3.b {

    /* renamed from: a */
    public final /* synthetic */ String f153125a;

    /* renamed from: b */
    public final /* synthetic */ ut3.b f153126b;

    public j0(k0 k0Var, String str, ut3.b bVar) {
        this.f153125a = str;
        this.f153126b = bVar;
    }

    @Override // fr3.b
    public void a(String str, int i16, int i17, Object obj) {
        ut3.b bVar;
        SnsMethodCalculate.markStartTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp$OnAcquiringFinderLivingNoticeStatus$1");
        try {
            StringBuilder sb6 = new StringBuilder("OnAcquiringFinderLivingNoticeStatus onServerCall, sns id is ");
            sb6.append(this.f153125a);
            sb6.append(", inner snsId is ");
            sb6.append(str);
            sb6.append(", errorCode is ");
            sb6.append(i17);
            sb6.append(", data is ");
            sb6.append(obj instanceof Integer ? (Integer) obj : "not Integer");
            com.tencent.mm.sdk.platformtools.m2.j("SnsAd.AdLandingFinderLivingNoticeBtnMutiComp", sb6.toString(), null);
            bVar = this.f153126b;
        } catch (Throwable unused) {
        }
        if (bVar == null) {
            SnsMethodCalculate.markEndTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp$OnAcquiringFinderLivingNoticeStatus$1");
            return;
        }
        int iIntValue = (i17 == 0 && (obj instanceof Integer)) ? ((Integer) obj).intValue() : CdnLogic.kAppTypeFestivalImage;
        Bundle bundle = new Bundle();
        bundle.putInt("status", iIntValue);
        bundle.putInt(OpenSDKTool4Assistant.EXTRA_ERROR_CODE, i17);
        ((vt3.b) bVar).e(bundle);
        SnsMethodCalculate.markEndTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp$OnAcquiringFinderLivingNoticeStatus$1");
    }
}
