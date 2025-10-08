package com.tencent.mm.plugin.appbrand.jsapi;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class m9 extends f {
    public static final int CTRL_INDEX = 403;
    public static final String NAME = "openOfflinePayView";

    /* renamed from: g, reason: collision with root package name */
    public final int f76783g = je.a.a(this);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        c0 c0Var = (c0) lVar;
        Activity activityU = c0Var.getRuntime().U();
        if (activityU == null) {
            c0Var.a(i16, o("fail:internal error invalid android context"));
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiOpenOfflinePayView", "mmActivity is null, invoke fail!", null);
            return;
        }
        ue.h.a(activityU).f(new l9(this, c0Var, i16));
        jSONObject.toString();
        AppBrandSysConfigWC appBrandSysConfigWCE = com.tencent.mm.plugin.appbrand.l.e(c0Var.getAppId());
        if (appBrandSysConfigWCE == null) {
            c0Var.a(i16, o("fail"));
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiOpenOfflinePayView", "sysConfig is null, invoke fail!", null);
            return;
        }
        com.tencent.mm.plugin.appbrand.k6 k6VarB = com.tencent.mm.plugin.appbrand.l.b(c0Var.getAppId());
        if (k6VarB == null) {
            c0Var.a(i16, o("fail"));
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiOpenOfflinePayView", "runtime is null, invoke fail!", null);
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
        intent.putExtra("wxapp_username", appBrandSysConfigWCE.f258266d);
        intent.putExtra("wxapp_path", currentUrl);
        ((nb0.q) ((ob0.o) bv4.n0.c(ob0.o.class))).getClass();
        intent.putExtra("key_from_scene", 7);
        oq4.l.n(activityU, "offline", ".ui.WalletOfflineEntranceUI", intent, this.f76783g);
    }
}
