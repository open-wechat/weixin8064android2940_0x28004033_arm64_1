package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.os.Bundle;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;

/* loaded from: classes4.dex */
public class m0 implements fr3.b {

    /* renamed from: a */
    public final /* synthetic */ String f153160a;

    /* renamed from: b */
    public final /* synthetic */ String f153161b;

    /* renamed from: c */
    public final /* synthetic */ String f153162c;

    /* renamed from: d */
    public final /* synthetic */ String f153163d;

    /* renamed from: e */
    public final /* synthetic */ String f153164e;

    /* renamed from: f */
    public final /* synthetic */ ut3.b f153165f;

    /* renamed from: g */
    public final /* synthetic */ n0 f153166g;

    public m0(n0 n0Var, String str, String str2, String str3, String str4, String str5, ut3.b bVar) {
        this.f153166g = n0Var;
        this.f153160a = str;
        this.f153161b = str2;
        this.f153162c = str3;
        this.f153163d = str4;
        this.f153164e = str5;
        this.f153165f = bVar;
    }

    @Override // fr3.b
    public void a(String str, int i16, int i17, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp$OnSubscriptionOfFinderLiving$1");
        com.tencent.mm.sdk.platformtools.m2.j("SnsAd.AdLandingFinderLivingNoticeBtnMutiComp", "OnSubscriptionOfFinderLiving onServerCall, sns id is " + this.f153160a + ", inner snsId is " + str, null);
        int i18 = i17 == 0 ? 513 : CdnLogic.kAppTypeFestivalImage;
        String str2 = this.f153161b;
        String str3 = this.f153162c;
        String str4 = this.f153163d;
        String str5 = this.f153164e;
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp$OnSubscriptionOfFinderLiving");
        this.f153166g.getClass();
        SnsMethodCalculate.markStartTimeMs("reportResultData", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp$OnSubscriptionOfFinderLiving");
        fr3.a aVar = new fr3.a();
        aVar.c(str, str2, str3, str4, str5, i17, 2);
        bv3.t0.a(aVar);
        SnsMethodCalculate.markEndTimeMs("reportResultData", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp$OnSubscriptionOfFinderLiving");
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp$OnSubscriptionOfFinderLiving");
        ut3.b bVar = this.f153165f;
        if (bVar != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("status", i18);
            bundle.putInt(OpenSDKTool4Assistant.EXTRA_ERROR_CODE, i17);
            ((vt3.b) bVar).e(bundle);
        }
        SnsMethodCalculate.markEndTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp$OnSubscriptionOfFinderLiving$1");
    }
}
