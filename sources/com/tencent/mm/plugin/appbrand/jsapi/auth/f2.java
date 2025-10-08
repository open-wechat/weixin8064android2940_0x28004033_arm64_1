package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import com.tencent.mm.plugin.appbrand.t8;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class f2 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1507;
    public static final String NAME = "getPhoneNumberForFakeNative";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String str;
        String str2;
        t8 t8Var = (t8) lVar;
        if (t8Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("JsApiGetPhoneNumberForFakeNative", "getPhoneNumberForFakeNative fail, env is null", null);
            return;
        }
        Context f139119d = t8Var.getF139119d();
        if (f139119d == null) {
            com.tencent.mm.sdk.platformtools.m2.s("JsApiGetPhoneNumberForFakeNative", "getPhoneNumberForFakeNative fail, context is null", null);
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 4);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            t8Var.a(i16, u(str2, jSONObject2));
            return;
        }
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.s("JsApiGetPhoneNumberForFakeNative", "getPhoneNumberForFakeNative fail, data is null", null);
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str != null ? str : "";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 4);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            t8Var.a(i16, u(str2, jSONObject3));
            return;
        }
        int iOptInt = jSONObject.optInt("businessId", -1);
        String strOptString = jSONObject.optString("displayName", "");
        String strOptString2 = jSONObject.optString("iconURL", "");
        String strOptString3 = jSONObject.optString("usageDescription", "");
        kotlin.jvm.internal.o.d(strOptString);
        kotlin.jvm.internal.o.d(strOptString3);
        kotlin.jvm.internal.o.d(strOptString2);
        JsApiGetPhoneNumberForFakeNative$GetPhoneNumRequest jsApiGetPhoneNumberForFakeNative$GetPhoneNumRequest = new JsApiGetPhoneNumberForFakeNative$GetPhoneNumRequest(iOptInt, strOptString, strOptString3, strOptString2);
        e2 e2Var = new e2(t8Var, i16, this);
        Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
        AppBrandProcessProxyUI.N6(f139119d, AppBrandProcessProxyUI.class, jsApiGetPhoneNumberForFakeNative$GetPhoneNumRequest, e2Var, null);
    }
}
