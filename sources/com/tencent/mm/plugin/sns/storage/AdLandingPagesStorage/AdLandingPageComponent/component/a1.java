package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class a1 implements pw3.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v0 f155305a;

    public a1(v0 v0Var) {
        this.f155305a = v0Var;
    }

    @Override // pw3.z
    public void a(String str, boolean z16, String str2, Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onFinish", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp$14");
        v0 v0Var = this.f155305a;
        v0.P(v0Var);
        String string = "";
        if (bundle != null) {
            string = bundle.getString("jsCallbackId", "");
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingNewH5Comp", "qr onFinish, extParams==null", null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingNewH5Comp", "qr onFinish, isSucc=" + z16 + ", errMsg=" + str2 + ", url=" + str + ", jsCallbackId=" + string, null);
        v0.Q(v0Var, string, z16);
        SnsMethodCalculate.markEndTimeMs("onFinish", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp$14");
    }
}
