package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.da;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class w0 implements da {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e1 f153245a;

    public w0(e1 e1Var) {
        this.f153245a = e1Var;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.da
    public void a(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onProgressBarShowedStatusChanged", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingGeneralVideoComponent$3");
        Intent intent = new Intent("com.tencent.mm.adlanding.video_progressbar_change");
        intent.putExtra("show", z16 ? 1 : 0);
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingGeneralVideoComponent");
        e1 e1Var = this.f153245a;
        int iO = e1Var.O();
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingGeneralVideoComponent");
        intent.putExtra("activity_code", iO);
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingGeneralVideoComponent");
        Context context = e1Var.f153062x;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingGeneralVideoComponent");
        u4.d.a(context).c(intent);
        SnsMethodCalculate.markEndTimeMs("onProgressBarShowedStatusChanged", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingGeneralVideoComponent$3");
    }
}
