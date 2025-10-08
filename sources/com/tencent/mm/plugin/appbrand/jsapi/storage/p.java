package com.tencent.mm.plugin.appbrand.jsapi.storage;

import android.os.Process;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.appstorage.z1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import h21.o0;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class p extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 17;
    public static final String NAME = "getStorage";

    public static void C(p pVar, String str, String str2, String str3, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        pVar.getClass();
        HashMap map = new HashMap();
        if (str2 == null) {
            str2 = "";
        }
        map.put("data", str2);
        if (str3 == null) {
            str3 = "";
        }
        map.put("dataType", str3);
        lVar.a(i16, pVar.r(str, map));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String str;
        String str2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strOptString = jSONObject.optString("key");
        int iOptInt = jSONObject.optInt("storageId", 0);
        if (z1.c(iOptInt)) {
            str = TextUtils.isEmpty(null) ? "fail:nonexistent storage space" : null;
            str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 800001);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            lVar.a(i16, u(str2, jSONObject2));
            return;
        }
        if (x8.K0(strOptString)) {
            str = TextUtils.isEmpty(null) ? "fail:invalid key" : null;
            str2 = str != null ? str : "";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 800003);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            lVar.a(i16, u(str2, jSONObject3));
            return;
        }
        String strD = D(lVar);
        if (x8.K0(strD)) {
            lVar.a(i16, o("fail:appID is empty"));
            return;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        o0 o0Var = (o0) lVar.b(o0.class);
        if (o0Var == null) {
            m2.e("MicroMsg.JsApiGetStorage", "invoke with appId[%s] callbackId[%d], NULL sysConfig", lVar.getAppId(), Integer.valueOf(i16));
            lVar.a(i16, o("fail:internal error"));
            return;
        }
        if (o0Var.f258278s != 1) {
            ot4.d.b(new n(this, strD, o0Var, iOptInt, strOptString, lVar, i16, jCurrentTimeMillis2), "JsApiGetStorage");
            return;
        }
        JsApiGetStorageTask jsApiGetStorageTask = new JsApiGetStorageTask();
        jsApiGetStorageTask.f78452f = strD;
        jsApiGetStorageTask.f78459p = strOptString;
        jsApiGetStorageTask.f78453g = iOptInt;
        jsApiGetStorageTask.f78462s = "" + Process.myPid() + "" + super.hashCode();
        jsApiGetStorageTask.f78454h = new o(this, jsApiGetStorageTask, lVar, i16, strOptString, jCurrentTimeMillis2, o0Var, jCurrentTimeMillis);
        jsApiGetStorageTask.d();
    }

    public String D(com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        return lVar.getAppId();
    }
}
