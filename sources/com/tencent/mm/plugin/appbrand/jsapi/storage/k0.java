package com.tencent.mm.plugin.appbrand.jsapi.storage;

import android.text.TextUtils;
import com.tencent.luggage.sdk.config.AppBrandSysConfigLU;
import com.tencent.mm.plugin.appbrand.appstorage.x1;
import com.tencent.mm.plugin.appbrand.appstorage.z1;
import com.tencent.mm.plugin.appbrand.jsapi.z0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import h21.o0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class k0 extends z0 {
    public static final int CTRL_INDEX = 16;
    public static final String NAME = "setStorageSync";

    public final String B(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str, String str2, String str3, int i16) {
        String str4;
        long jCurrentTimeMillis = System.currentTimeMillis();
        o0 o0Var = (o0) lVar.b(o0.class);
        try {
            JsApiSetStorageTask jsApiSetStorageTask = new JsApiSetStorageTask();
            jsApiSetStorageTask.f78466f = lVar.getAppId();
            jsApiSetStorageTask.f78467g = i16;
            jsApiSetStorageTask.y(str, str2, str3);
            if (jsApiSetStorageTask.e()) {
                str4 = jsApiSetStorageTask.f78477t;
            } else {
                m2.e("Luggage.FULL.JsApiSetStorageSync", "invokeWithDB appId[%s] key[%s] execSync failed", lVar.getAppId(), str);
                str4 = "fail";
            }
            return str4;
        } finally {
            x1.a(1, 1, z1.b(str, str2), 1, System.currentTimeMillis() - jCurrentTimeMillis, o0Var);
        }
    }

    public final String C(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str, String str2, String str3, int i16) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        o0 o0Var = (o0) lVar.b(o0.class);
        try {
            int i17 = o0Var.f258278s;
            String str4 = o0Var.f258280u;
            return m0.d(((com.tencent.mm.plugin.appbrand.luggage.customize.b) ((vd.a) uc.f.a(vd.a.class))).b(lVar.getAppId(), i17, str4).l(i16, lVar.getAppId(), str, str2, str3));
        } finally {
            x1.a(2, 1, z1.b(str, str2), 1, System.currentTimeMillis() - jCurrentTimeMillis, o0Var);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    public String z(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject) throws JSONException {
        String strB;
        String str;
        String str2;
        String strOptString = jSONObject.optString("key");
        String strOptString2 = jSONObject.optString("data");
        String strOptString3 = jSONObject.optString("dataType");
        int iOptInt = jSONObject.optInt("storageId", 0);
        if (x8.K0(strOptString)) {
            str = TextUtils.isEmpty(null) ? "fail:invalid key" : null;
            str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 800003);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            return u(str2, jSONObject2);
        }
        if (z1.c(iOptInt)) {
            str = TextUtils.isEmpty(null) ? "fail:nonexistent storage space" : null;
            str2 = str != null ? str : "";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 800001);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            return u(str2, jSONObject3);
        }
        if (x8.K0(lVar.getAppId())) {
            return o("fail:appID is empty");
        }
        o0 o0Var = (o0) lVar.b(o0.class);
        if (strOptString.length() + (strOptString2 != null ? strOptString2.length() : 0) > (o0Var instanceof AppBrandSysConfigLU ? ((AppBrandSysConfigLU) o0Var).Y.f72785i : 1048576)) {
            return o("fail:entry size limit reached");
        }
        int i16 = o0Var.f258278s;
        if (o0.a(i16)) {
            strB = C(lVar, strOptString, strOptString2, strOptString3, iOptInt);
        } else if (i16 == 3) {
            String strC = C(lVar, strOptString, strOptString2, strOptString3, iOptInt);
            B(lVar, strOptString, strOptString2, strOptString3, iOptInt);
            strB = strC;
        } else {
            strB = B(lVar, strOptString, strOptString2, strOptString3, iOptInt);
        }
        return o(strB);
    }
}
