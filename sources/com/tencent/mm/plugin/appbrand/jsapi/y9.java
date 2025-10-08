package com.tencent.mm.plugin.appbrand.jsapi;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class y9 extends f {
    public static final int CTRL_INDEX = 618;
    public static final String NAME = "openWCPayLQTDepositPlan";

    /* renamed from: g, reason: collision with root package name */
    public final int f79013g = je.a.a(this);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        c0 c0Var = (c0) lVar;
        Activity activityU = c0Var.getRuntime().U();
        if (activityU == null) {
            c0Var.a(i16, o("fail:internal error invalid android context"));
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiOpenWCPayLQTDepositPlan", "mmActivity is null, invoke fail!", null);
            return;
        }
        ue.h.a(activityU).f(new x9(this, activityU, c0Var, i16));
        AppBrandSysConfigWC appBrandSysConfigWCE = com.tencent.mm.plugin.appbrand.l.e(c0Var.getAppId());
        if (appBrandSysConfigWCE == null) {
            c0Var.a(i16, o("fail"));
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiOpenWCPayLQTDepositPlan", "sysConfig is null, invoke fail!", null);
            return;
        }
        com.tencent.mm.plugin.appbrand.k6 k6VarB = com.tencent.mm.plugin.appbrand.l.b(c0Var.getAppId());
        if (k6VarB == null) {
            c0Var.a(i16, o("fail"));
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiOpenWCPayLQTDepositPlan", "runtime is null, invoke fail!", null);
            return;
        }
        String currentUrl = k6VarB.d0().getCurrentUrl();
        String strOptString = jSONObject.optString("routURL");
        Bundle bundle = new Bundle();
        bundle.putString("appId", c0Var.getAppId());
        bundle.putString("timeStamp", jSONObject.optString("timeStamp"));
        bundle.putString("nonceStr", jSONObject.optString("nonceStr"));
        bundle.putString("packageExt", jSONObject.optString("package"));
        bundle.putString("signtype", jSONObject.optString("signType"));
        bundle.putString("paySignature", jSONObject.optString("paySign"));
        bundle.putString("pay_channel", jSONObject.optString("pay_channel"));
        bundle.putString("routeURL", jSONObject.optString("routURL"));
        bundle.putString("wxapp_username", appBrandSysConfigWCE.f258266d);
        bundle.putInt("jsapi_scene", 21);
        bundle.putString("command_word", NAME);
        bundle.putString("wxapp_path", currentUrl);
        bundle.putInt("source_type", 2);
        if (TextUtils.isEmpty(strOptString)) {
            oq4.l.n(activityU, "wallet", ".ui.WalletJsApiAdapterUI", new Intent().putExtras(bundle), this.f79013g);
        } else if ("LQTFixedDepositPlanList".equals(strOptString)) {
            ((mq4.p) bv4.n0.c(mq4.p.class)).startLqtFixedDepositPlanListUseCase(activityU, bundle);
            c0Var.a(i16, o("ok"));
        } else {
            c0Var.a(i16, o("fail:auth denied"));
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiOpenWCPayLQTDepositPlan", "routURL auth failed!", null);
        }
    }
}
