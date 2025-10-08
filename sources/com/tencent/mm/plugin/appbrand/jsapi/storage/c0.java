package com.tencent.mm.plugin.appbrand.jsapi.storage;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.appstorage.z1;
import com.tencent.mm.plugin.appbrand.jsapi.z0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import h21.o0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class c0 extends z0 {
    public static final int CTRL_INDEX = 98;
    public static final String NAME = "removeStorageSync";

    public final void B(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str, int i16) {
        o0 o0Var = (o0) lVar.b(o0.class);
        ((com.tencent.mm.plugin.appbrand.luggage.customize.b) ((vd.a) uc.f.a(vd.a.class))).b(lVar.getAppId(), o0Var.f258278s, o0Var.f258280u).o(i16, lVar.getAppId(), str);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    public String z(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject) throws JSONException {
        String str;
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
        if (x8.K0(lVar.getAppId())) {
            return o("fail:appID is empty");
        }
        int i16 = ((o0) lVar.b(o0.class)).f258278s;
        if (o0.a(i16)) {
            B(lVar, strOptString, iOptInt);
        } else if (i16 == 3) {
            B(lVar, strOptString, iOptInt);
            JsApiRemoveStorageTask jsApiRemoveStorageTask = new JsApiRemoveStorageTask();
            jsApiRemoveStorageTask.f78463f = lVar.getAppId();
            jsApiRemoveStorageTask.f78464g = iOptInt;
            jsApiRemoveStorageTask.f78465h = strOptString;
            jsApiRemoveStorageTask.e();
        } else {
            JsApiRemoveStorageTask jsApiRemoveStorageTask2 = new JsApiRemoveStorageTask();
            jsApiRemoveStorageTask2.f78463f = lVar.getAppId();
            jsApiRemoveStorageTask2.f78464g = iOptInt;
            jsApiRemoveStorageTask2.f78465h = strOptString;
            jsApiRemoveStorageTask2.e();
        }
        return o("ok");
    }
}
