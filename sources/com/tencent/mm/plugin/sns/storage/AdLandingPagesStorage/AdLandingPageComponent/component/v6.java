package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class v6 implements pw3.z {

    /* renamed from: a */
    public final /* synthetic */ y6 f155835a;

    public v6(y6 y6Var) {
        this.f155835a = y6Var;
    }

    @Override // pw3.z
    public void a(String str, boolean z16, String str2, Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onFinish", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageQRCodeBtnComp$1");
        com.tencent.mm.sdk.platformtools.m2.j("SnsAd.AdLandingPageQRCodeBtnComp", "onFinish, isSucc=" + z16 + ", errMsg=" + str2 + ", url=" + str, null);
        y6 y6Var = this.f155835a;
        y6Var.getClass();
        SnsMethodCalculate.markStartTimeMs("removeQRCodeTip", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageQRCodeBtnComp");
        ((rd5.t0) rd5.t0.f344539d).B(new w6(y6Var));
        SnsMethodCalculate.markEndTimeMs("removeQRCodeTip", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageQRCodeBtnComp");
        SnsMethodCalculate.markEndTimeMs("onFinish", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageQRCodeBtnComp$1");
    }
}
