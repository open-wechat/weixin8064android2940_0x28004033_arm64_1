package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.kinda.framework.jsapi.IPCInvoke_KindaJSInvoke;
import com.tencent.mm.sdk.platformtools.z9;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class z extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1130;
    public static final String NAME = "notifyDcpPaymentCallback";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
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
        String strOptString = jSONObject.optString("ret_status");
        String strOptString2 = jSONObject.optString("dcp_token");
        Bundle bundle = new Bundle();
        bundle.putString("ret_status", strOptString);
        bundle.putString("dcp_token", strOptString2);
        bundle.putString("jsapiName", NAME);
        bundle.putInt("jsapi_type", 1);
        com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, bundle, IPCInvoke_KindaJSInvoke.class, y.f77821d);
        String str = TextUtils.isEmpty(null) ? "ok" : null;
        if (str == null) {
            str = "";
        }
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 0);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        c0Var.a(i16, u(str, jSONObject2));
    }
}
