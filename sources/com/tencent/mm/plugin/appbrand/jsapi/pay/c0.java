package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.plugin.appbrand.k6;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class c0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1249;
    public static final String NAME = "openHKOfflinePayView";

    /* renamed from: g, reason: collision with root package name */
    public final int f77714g = je.a.a(this);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        af0.c.b("MicroMsg.JsApiOpenHKOfflinePay", "start openHKOfflinePayView", new Object[0]);
        if (c0Var == null || jSONObject == null) {
            return;
        }
        Activity activityP0 = c0Var.p0();
        kotlin.jvm.internal.o.f(activityP0, "getPageContext(...)");
        Intent intent = new Intent();
        intent.putExtra("from_hk", 1);
        intent.putExtra("appId", c0Var.getAppId());
        String string = jSONObject.getString("timeStamp");
        if (!(string == null || string.length() == 0)) {
            intent.putExtra("timeStamp", string);
        }
        String string2 = jSONObject.getString("nonceStr");
        if (!(string2 == null || string2.length() == 0)) {
            intent.putExtra("nonceStr", string2);
        }
        String string3 = jSONObject.getString("package");
        if (!(string3 == null || string3.length() == 0)) {
            intent.putExtra("packageExt", string3);
        }
        String string4 = jSONObject.getString("signType");
        if (!(string4 == null || string4.length() == 0)) {
            intent.putExtra("signtype", string4);
        }
        String string5 = jSONObject.getString("paySign");
        if (!(string5 == null || string5.length() == 0)) {
            intent.putExtra("paySignature", string5);
        }
        intent.putExtra("source_type", 2);
        intent.putExtra("intent_jump_ui", NAME);
        AppBrandSysConfigWC appBrandSysConfigWCE = com.tencent.mm.plugin.appbrand.l.e(c0Var.getAppId());
        String str = appBrandSysConfigWCE != null ? appBrandSysConfigWCE.f258266d : "";
        k6 k6VarB = com.tencent.mm.plugin.appbrand.l.b(c0Var.getAppId());
        String currentUrl = k6VarB != null ? k6VarB.d0().getCurrentUrl() : "";
        if (!(str == null || str.length() == 0)) {
            intent.putExtra("wxapp_username", str);
        }
        if (!(currentUrl == null || currentUrl.length() == 0)) {
            intent.putExtra("wxapp_path", currentUrl);
        }
        ue.h.a(activityP0).f(new b0(this, c0Var, i16));
        oq4.l.n(activityP0, "wallet", ".ui.WalletJsApiAdapterUI", intent, this.f77714g);
    }
}
