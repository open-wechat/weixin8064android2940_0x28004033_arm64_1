package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.os.Bundle;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;

/* loaded from: classes4.dex */
public class g0 implements fr3.b {

    /* renamed from: a */
    public final /* synthetic */ String f153084a;

    /* renamed from: b */
    public final /* synthetic */ String f153085b;

    /* renamed from: c */
    public final /* synthetic */ String f153086c;

    /* renamed from: d */
    public final /* synthetic */ String f153087d;

    /* renamed from: e */
    public final /* synthetic */ String f153088e;

    /* renamed from: f */
    public final /* synthetic */ ut3.b f153089f;

    /* renamed from: g */
    public final /* synthetic */ h0 f153090g;

    public g0(h0 h0Var, String str, String str2, String str3, String str4, String str5, ut3.b bVar) {
        this.f153090g = h0Var;
        this.f153084a = str;
        this.f153085b = str2;
        this.f153086c = str3;
        this.f153087d = str4;
        this.f153088e = str5;
        this.f153089f = bVar;
    }

    @Override // fr3.b
    public void a(String str, int i16, int i17, Object obj) {
        int i18;
        SnsMethodCalculate.markStartTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnComp$OnSubscriptionOfFinderLiving$1");
        com.tencent.mm.sdk.platformtools.m2.j("SnsAd.FinderLivingNoticeComp", "Subscription out sns id is " + this.f153084a + ", inner snsId is " + str, null);
        if (i17 == 0) {
            i18 = 513;
            com.tencent.mm.plugin.sns.ad.widget.living.i0.g(str, 513);
        } else {
            i18 = CdnLogic.kAppTypeFestivalImage;
        }
        int i19 = i18;
        String str2 = this.f153085b;
        String str3 = this.f153086c;
        String str4 = this.f153087d;
        String str5 = this.f153088e;
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnComp$OnSubscriptionOfFinderLiving");
        this.f153090g.getClass();
        SnsMethodCalculate.markStartTimeMs("reportResultData", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnComp$OnSubscriptionOfFinderLiving");
        fr3.a aVar = new fr3.a();
        aVar.c(str, str2, str3, str4, str5, i17, 0);
        bv3.t0.a(aVar);
        SnsMethodCalculate.markEndTimeMs("reportResultData", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnComp$OnSubscriptionOfFinderLiving");
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnComp$OnSubscriptionOfFinderLiving");
        ut3.b bVar = this.f153089f;
        if (bVar != null) {
            Bundle bundle = new Bundle();
            bundle.putInt(OpenSDKTool4Assistant.EXTRA_ERROR_CODE, i17);
            bundle.putInt("status", i19);
            ((vt3.b) bVar).e(bundle);
        }
        SnsMethodCalculate.markEndTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnComp$OnSubscriptionOfFinderLiving$1");
    }
}
