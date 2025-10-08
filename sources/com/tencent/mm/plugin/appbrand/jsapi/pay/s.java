package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.plugin.appbrand.k6;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class s extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1311;
    public static final String NAME = "getEncryptHKPasswd";

    /* renamed from: g, reason: collision with root package name */
    public final int f77795g = je.a.a(this);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        af0.c.b("MicroMsg.JsApiGetEncryptHKPasswdWC", "start JsApiGetEncryptHKPasswdWC", new Object[0]);
        if (c0Var == null || jSONObject == null) {
            return;
        }
        Activity activityP0 = c0Var.p0();
        kotlin.jvm.internal.o.f(activityP0, "getPageContext(...)");
        Intent intent = new Intent();
        intent.putExtra("appId", c0Var.getAppId());
        String string = null;
        try {
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e16);
        }
        String string2 = jSONObject.has("timeStamp") ? jSONObject.getString("timeStamp") : null;
        if (!(string2 == null || string2.length() == 0)) {
            intent.putExtra("timeStamp", string2);
        }
        try {
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e17);
        }
        String string3 = jSONObject.has("nonceStr") ? jSONObject.getString("nonceStr") : null;
        if (!(string3 == null || string3.length() == 0)) {
            intent.putExtra("nonceStr", string3);
        }
        try {
        } catch (Exception e18) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e18);
        }
        String string4 = jSONObject.has("package") ? jSONObject.getString("package") : null;
        if (!(string4 == null || string4.length() == 0)) {
            intent.putExtra("packageExt", string4);
        }
        try {
        } catch (Exception e19) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e19);
        }
        String string5 = jSONObject.has("signType") ? jSONObject.getString("signType") : null;
        if (!(string5 == null || string5.length() == 0)) {
            intent.putExtra("signtype", string5);
        }
        try {
            if (jSONObject.has("paySign")) {
                string = jSONObject.getString("paySign");
            }
        } catch (Exception e26) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e26);
        }
        if (!(string == null || string.length() == 0)) {
            intent.putExtra("paySignature", string);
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
        ue.h.a(activityP0).f(new r(this, c0Var, i16));
        oq4.l.n(activityP0, "wallet", ".ui.WalletJsApiAdapterUI", intent, this.f77795g);
    }
}
