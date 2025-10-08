package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.pluginsdk.wallet.WalletJsapiData;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class w1 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 976;
    public static final String NAME = "requestPersonalPay";

    /* renamed from: g, reason: collision with root package name */
    public final int f77818g = je.a.a(this);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        AppBrandInitConfigWC appBrandInitConfigWCA0;
        AppBrandStatObject appBrandStatObject;
        AppBrandInitConfigWC appBrandInitConfigWCA02;
        AppBrandStatObject appBrandStatObject2;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        com.tencent.mm.sdk.platformtools.m2.j("JsApiRequestPersonalPay", "[invoke JsApiRequestPersonalPay]", null);
        if (c0Var == null) {
            return;
        }
        if (c0Var.I0() == null) {
            c0Var.a(i16, o("fail:internal error"));
            return;
        }
        if (jSONObject == null) {
            c0Var.a(i16, o("fail:invalid data"));
            return;
        }
        String strOptString = jSONObject.optString("out_prepay_id");
        if (TextUtils.isEmpty(strOptString)) {
            c0Var.a(i16, o("fail: out_prepay_id is empty"));
            return;
        }
        k6 k6VarI0 = c0Var.I0();
        int i17 = (k6VarI0 == null || (appBrandInitConfigWCA02 = k6VarI0.a0()) == null || (appBrandStatObject2 = appBrandInitConfigWCA02.R1) == null) ? 1000 : appBrandStatObject2.f82713f;
        k6 k6VarI02 = c0Var.I0();
        int iA = WalletJsapiData.a(i17, (k6VarI02 == null || (appBrandInitConfigWCA0 = k6VarI02.a0()) == null || (appBrandStatObject = appBrandInitConfigWCA0.R1) == null) ? 0 : appBrandStatObject.f82716i);
        Intent intent = new Intent();
        intent.putExtra("key_app_id", c0Var.I0().f70470m);
        intent.putExtra("out_prepay_id", strOptString);
        intent.putExtra("payChannel", iA);
        ue.h.a(c0Var.getF139119d()).f(new v1(this, new WeakReference(c0Var), i16));
        oq4.l.n(c0Var.getF139119d(), "remittance", ".ui.PersonalPayRemittanceUI", intent, this.f77818g);
    }
}
