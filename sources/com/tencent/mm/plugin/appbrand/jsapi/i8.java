package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.kinda.framework.jsapi.IPCInvoke_KindaJSInvoke;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class i8 extends f {
    private static final int CTRL_INDEX = 1157;
    private static final String NAME = "notifyWCPayResult";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        c0 c0Var = (c0) lVar;
        if (c0Var == null) {
            return;
        }
        if (c0Var.getRuntime() == null) {
            c0Var.a(i16, o("fail:internal error"));
            return;
        }
        if (jSONObject == null) {
            c0Var.a(i16, o("fail:invalid data"));
            return;
        }
        h8 h8Var = h8.f76502d;
        Bundle bundle = new Bundle();
        bundle.putString("appId", c0Var.getAppId());
        bundle.putString("timeStamp", jSONObject.optString("timeStamp"));
        bundle.putString("bizEventKey", jSONObject.optString("bizEventKey"));
        bundle.putString("jsapiName", NAME);
        bundle.putInt("jsapi_type", 1);
        com.tencent.mm.ipcinvoker.d0.d(com.tencent.mm.sdk.platformtools.z9.f182649a, bundle, IPCInvoke_KindaJSInvoke.class, h8Var);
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
