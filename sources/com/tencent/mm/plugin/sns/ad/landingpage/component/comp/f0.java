package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.os.Bundle;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public class f0 implements tt3.a {

    /* renamed from: d */
    public final Reference f153074d;

    /* renamed from: e */
    public final boolean f153075e;

    public f0(i0 i0Var, boolean z16) {
        this.f153074d = new WeakReference(i0Var);
        this.f153075e = z16;
    }

    @Override // tt3.a
    @st3.b
    public void onCallbackFromServer(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCallbackFromServer", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnComp$OnFinderLivingNoticeStatusOnClient");
        try {
            int iF = com.tencent.mm.sdk.platformtools.c2.f(bundle, "status", CdnLogic.kAppTypeFestivalImage);
            int iF2 = com.tencent.mm.sdk.platformtools.c2.f(bundle, OpenSDKTool4Assistant.EXTRA_ERROR_CODE, 0);
            i0 i0Var = (i0) this.f153074d.get();
            if (i0Var != null) {
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnComp");
                SnsMethodCalculate.markStartTimeMs("closeProgressDialog", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnComp");
                com.tencent.mm.ui.widget.dialog.r3 r3Var = i0Var.C;
                if (r3Var != null && r3Var.isShowing()) {
                    r3Var.dismiss();
                }
                SnsMethodCalculate.markEndTimeMs("closeProgressDialog", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnComp");
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnComp");
                if (!this.f153075e) {
                    SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnComp");
                    SnsMethodCalculate.markStartTimeMs("showSubscribingResult", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnComp");
                    fr3.h.b(i0Var.f155306d, iF2);
                    SnsMethodCalculate.markEndTimeMs("showSubscribingResult", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnComp");
                    SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnComp");
                }
                i0Var.f0(iF);
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onCallbackFromServer", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnComp$OnFinderLivingNoticeStatusOnClient");
    }
}
