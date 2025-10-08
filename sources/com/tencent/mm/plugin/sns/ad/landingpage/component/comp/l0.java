package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.os.Bundle;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public class l0 implements tt3.a {

    /* renamed from: d */
    public final Reference f153153d;

    /* renamed from: e */
    public final boolean f153154e;

    public l0(o0 o0Var, boolean z16) {
        this.f153153d = new WeakReference(o0Var);
        this.f153154e = z16;
    }

    @Override // tt3.a
    @st3.b
    public void onCallbackFromServer(Bundle bundle) {
        o0 o0Var;
        boolean z16 = this.f153154e;
        SnsMethodCalculate.markStartTimeMs("onCallbackFromServer", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp$OnFinderLivingNoticeStatusOnClient");
        try {
            o0Var = (o0) this.f153153d.get();
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("SnsAd.AdLandingFinderLivingNoticeBtnMutiComp", th6, "onFinderLivingNoticeStatusOnClient failed.", new Object[0]);
        }
        if (o0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("SnsAd.AdLandingFinderLivingNoticeBtnMutiComp", "OnFinderLivingNoticeStatusOnClient onCallbackFromServer, comp is null", null);
            SnsMethodCalculate.markEndTimeMs("onCallbackFromServer", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp$OnFinderLivingNoticeStatusOnClient");
            return;
        }
        int iF = com.tencent.mm.sdk.platformtools.c2.f(bundle, "status", CdnLogic.kAppTypeFestivalImage);
        int iF2 = com.tencent.mm.sdk.platformtools.c2.f(bundle, OpenSDKTool4Assistant.EXTRA_ERROR_CODE, 0);
        com.tencent.mm.sdk.platformtools.m2.j("SnsAd.AdLandingFinderLivingNoticeBtnMutiComp", "OnFinderLivingNoticeStatusOnClient onCallbackFromServer, mRequestNoticeStatus is " + z16 + ", status is " + iF + ", errorCode is " + iF2, null);
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("SnsAd.AdLandingFinderLivingNoticeBtnMutiComp", " request status, status is " + iF + ", errorCode is " + iF2, null);
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
            o0Var.g0(iF);
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("SnsAd.AdLandingFinderLivingNoticeBtnMutiComp", " do appointment callback, status is " + iF + ", errorCode is " + iF2, null);
            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
            SnsMethodCalculate.markStartTimeMs("closeProgressDialog", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
            com.tencent.mm.ui.widget.dialog.r3 r3Var = o0Var.C;
            if (r3Var != null && r3Var.isShowing()) {
                r3Var.dismiss();
            }
            SnsMethodCalculate.markEndTimeMs("closeProgressDialog", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
            o0.e0(o0Var, iF2);
        }
        SnsMethodCalculate.markStartTimeMs("access$402", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
        o0Var.D = 2;
        SnsMethodCalculate.markEndTimeMs("access$402", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp");
        SnsMethodCalculate.markEndTimeMs("onCallbackFromServer", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFinderLivingNoticeBtnMutiComp$OnFinderLivingNoticeStatusOnClient");
    }
}
