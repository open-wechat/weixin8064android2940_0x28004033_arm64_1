package com.tencent.mm.plugin.appbrand.jsapi.bluetooth;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class a0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 1064;
    private static final String NAME = "setBluetoothBackgroundMode";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String str;
        String str2;
        com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) lVar;
        if (yVar == null) {
            m2.s("MicroMsg.AppBrand.JsApiSetBluetoothBackgroundMode", "invoke, service is null", null);
            return;
        }
        e eVarB = b.b(yVar.getAppId());
        if (eVarB == null) {
            m2.s("MicroMsg.AppBrand.JsApiSetBluetoothBackgroundMode", "invoke, may not open ble", null);
            str = TextUtils.isEmpty(null) ? "fail:not init" : null;
            str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 1500101);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            yVar.a(i16, u(str2, jSONObject2));
            return;
        }
        if (!eVarB.f75553e) {
            m2.s("MicroMsg.AppBrand.JsApiSetBluetoothBackgroundMode", "invoke, may not open ble background", null);
            str = TextUtils.isEmpty(null) ? "fail:not init" : null;
            str2 = str != null ? str : "";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 1500101);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            yVar.a(i16, u(str2, jSONObject3));
            return;
        }
        if (jSONObject == null || !jSONObject.has("enable")) {
            m2.s("MicroMsg.AppBrand.JsApiSetBluetoothBackgroundMode", "invoke, data is illegal, data: " + jSONObject, null);
            str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
            str2 = str != null ? str : "";
            String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject4 = new JSONObject();
            try {
                jSONObject4.put("errno", 101);
            } catch (Exception e18) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
            }
            yVar.a(i16, u(str2, jSONObject4));
            return;
        }
        try {
            boolean z16 = jSONObject.getBoolean("enable");
            m2.j("MicroMsg.AppBrand.JsApiSetBluetoothBackgroundMode", "invoke, enable: " + z16, null);
            AppBrandRuntime runtime = yVar.getRuntime();
            if (runtime == null) {
                m2.s("MicroMsg.AppBrand.JsApiSetBluetoothBackgroundMode", "invoke, runtime is null", null);
                str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
                str2 = str != null ? str : "";
                String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                JSONObject jSONObject5 = new JSONObject();
                try {
                    jSONObject5.put("errno", 4);
                } catch (Exception e19) {
                    m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e19);
                }
                yVar.a(i16, u(str2, jSONObject5));
                return;
            }
            if (!z16) {
                h hVar = i.f75570b;
                s sVarC = hVar.c(runtime);
                if (sVarC != null) {
                    sVarC.c7(true);
                }
                hVar.b(runtime);
                str = TextUtils.isEmpty(null) ? "ok" : null;
                str2 = str != null ? str : "";
                String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                JSONObject jSONObject6 = new JSONObject();
                try {
                    jSONObject6.put("errno", 0);
                } catch (Exception e26) {
                    m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e26);
                }
                yVar.a(i16, u(str2, jSONObject6));
                return;
            }
            s sVarA = i.f75570b.a(runtime);
            try {
                sVarA.o2();
                try {
                    sVarA.o();
                    str = TextUtils.isEmpty(null) ? "ok" : null;
                    str2 = str != null ? str : "";
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    JSONObject jSONObject7 = new JSONObject();
                    try {
                        jSONObject7.put("errno", 0);
                    } catch (Exception e27) {
                        m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e27);
                    }
                    yVar.a(i16, u(str2, jSONObject7));
                } catch (j e28) {
                    m2.s("MicroMsg.AppBrand.JsApiSetBluetoothBackgroundMode", "invoke, enable fail since " + e28, null);
                    yVar.a(i16, q(e28.f75574e, e28.f75573d, null));
                }
            } catch (j e29) {
                m2.s("MicroMsg.AppBrand.JsApiSetBluetoothBackgroundMode", "invoke, checkCanIEnable fail since " + e29, null);
                yVar.a(i16, q(e29.f75574e, e29.f75573d, null));
            }
        } catch (JSONException e36) {
            m2.s("MicroMsg.AppBrand.JsApiSetBluetoothBackgroundMode", "invoke, parse data fail since " + e36, null);
            str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
            str2 = str != null ? str : "";
            String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject8 = new JSONObject();
            try {
                jSONObject8.put("errno", 101);
            } catch (Exception e37) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e37);
            }
            yVar.a(i16, u(str2, jSONObject8));
        }
    }
}
