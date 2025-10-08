package com.tencent.mm.plugin.appbrand.jsapi;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class da extends f {
    public static final int CTRL_INDEX = 616;
    public static final String NAME = "openWCPayLQTDetail";

    /* renamed from: g, reason: collision with root package name */
    public Activity f76021g;

    /* renamed from: h, reason: collision with root package name */
    public final int f76022h = je.a.a(this);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        c0 c0Var = (c0) lVar;
        Activity activityU = c0Var.getRuntime().U();
        if (activityU == null) {
            c0Var.a(i16, o("fail:internal error invalid android context"));
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiOpenWCPayLQTDetail", "mmActivity is null, invoke fail!", null);
            return;
        }
        this.f76021g = activityU;
        ue.h.a(activityU).f(new ba(this, jSONObject.optInt("auto_jump_charge_setting"), jSONObject.optInt("show_open_toast"), activityU, c0Var, i16));
        AppBrandSysConfigWC appBrandSysConfigWCE = com.tencent.mm.plugin.appbrand.l.e(c0Var.getAppId());
        if (appBrandSysConfigWCE == null) {
            c0Var.a(i16, o("fail"));
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiOpenWCPayLQTDetail", "sysConfig is null, invoke fail!", null);
            return;
        }
        com.tencent.mm.plugin.appbrand.k6 k6VarB = com.tencent.mm.plugin.appbrand.l.b(c0Var.getAppId());
        if (k6VarB == null) {
            c0Var.a(i16, o("fail"));
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiOpenWCPayLQTDetail", "runtime is null, invoke fail!", null);
            return;
        }
        String currentUrl = k6VarB.d0().getCurrentUrl();
        Intent intent = new Intent();
        intent.putExtra("appId", c0Var.getAppId());
        intent.putExtra("timeStamp", jSONObject.optString("timeStamp"));
        intent.putExtra("nonceStr", jSONObject.optString("nonceStr"));
        intent.putExtra("packageExt", jSONObject.optString("package"));
        intent.putExtra("signtype", jSONObject.optString("signType"));
        intent.putExtra("paySignature", jSONObject.optString("paySign"));
        intent.putExtra("pay_channel", jSONObject.optString("pay_channel"));
        intent.putExtra("wxapp_username", appBrandSysConfigWCE.f258266d);
        intent.putExtra("jsapi_scene", 19);
        intent.putExtra("command_word", NAME);
        intent.putExtra("wxapp_path", currentUrl);
        intent.putExtra("source_type", 2);
        oq4.l.n(activityU, "wallet", ".ui.WalletJsApiAdapterUI", intent, this.f76022h);
    }
}
