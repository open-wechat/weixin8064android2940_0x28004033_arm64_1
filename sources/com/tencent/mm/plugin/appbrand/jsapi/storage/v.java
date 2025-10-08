package com.tencent.mm.plugin.appbrand.jsapi.storage;

import android.os.Process;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.appstorage.n1;
import com.tencent.mm.plugin.appbrand.appstorage.x1;
import com.tencent.mm.plugin.appbrand.appstorage.z1;
import com.tencent.mm.plugin.appbrand.jsapi.z0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import h21.o0;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class v extends z0 {
    public static final int CTRL_INDEX = 17;
    public static final String NAME = "getStorageSync";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    public String z(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject) throws JSONException {
        String str;
        int i16;
        String str2;
        String strOptString = jSONObject.optString("key");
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
        String appId = lVar.getAppId();
        if (x8.K0(appId)) {
            return o("fail:appID is empty");
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        o0 o0Var = (o0) lVar.b(o0.class);
        int i17 = o0Var.f258278s;
        String str5 = o0Var.f258280u;
        if (i17 != 1) {
            Object[] objArrN = ((com.tencent.mm.plugin.appbrand.luggage.customize.b) ((vd.a) uc.f.a(vd.a.class))).b(lVar.getAppId(), i17, str5).n(iOptInt, appId, strOptString);
            i16 = 2;
            if (((n1) objArrN[0]) == n1.NONE) {
                str = (String) objArrN[1];
                str = (String) objArrN[2];
            } else {
                str = null;
            }
        } else {
            JsApiGetStorageTask jsApiGetStorageTask = new JsApiGetStorageTask();
            jsApiGetStorageTask.f78452f = appId;
            jsApiGetStorageTask.f78453g = iOptInt;
            jsApiGetStorageTask.f78459p = strOptString;
            jsApiGetStorageTask.f78462s = "" + Process.myPid() + "" + hashCode();
            jsApiGetStorageTask.e();
            str = jsApiGetStorageTask.f78460q;
            str = jsApiGetStorageTask.f78461r;
            i16 = 1;
        }
        x1.a(i16, 2, z1.b(strOptString, str), 1, System.currentTimeMillis() - jCurrentTimeMillis, o0Var);
        String str6 = str == null ? "fail:data not found" : "ok";
        HashMap map = new HashMap();
        if (str == null) {
            str = "";
        }
        map.put("data", str);
        map.put("dataType", str != null ? str : "");
        return r(str6, map);
    }
}
