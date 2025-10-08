package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;

/* loaded from: classes4.dex */
public class d0 implements fr3.b {

    /* renamed from: a */
    public final /* synthetic */ String f153053a;

    /* renamed from: b */
    public final /* synthetic */ ut3.b f153054b;

    public d0(e0 e0Var, String str, ut3.b bVar) {
        this.f153053a = str;
        this.f153054b = bVar;
    }

    @Override // fr3.b
    public void a(String str, int i16, int i17, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnComp$OnAcquiringFinderLivingNoticeStatus$1");
        try {
            com.tencent.mm.sdk.platformtools.m2.j("SnsAd.FinderLivingNoticeComp", "Subscription out sns id is " + this.f153053a + ", inner snsId is " + str + "errorCode = " + i17, null);
        } catch (Throwable unused) {
        }
        if (i17 == 0 && (obj instanceof Integer)) {
            com.tencent.mm.plugin.sns.ad.widget.living.i0.g(str, ((Integer) obj).intValue());
            ut3.b bVar = this.f153054b;
            if (bVar == null) {
                SnsMethodCalculate.markEndTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnComp$OnAcquiringFinderLivingNoticeStatus$1");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("status", ((Integer) obj).intValue());
            bundle.putInt(OpenSDKTool4Assistant.EXTRA_ERROR_CODE, i17);
            ((vt3.b) bVar).e(bundle);
            SnsMethodCalculate.markEndTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnComp$OnAcquiringFinderLivingNoticeStatus$1");
            return;
        }
        SnsMethodCalculate.markEndTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnComp$OnAcquiringFinderLivingNoticeStatus$1");
    }
}
