package com.tencent.mm.plugin.appbrand.jsapi.storage;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.appstorage.z1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import h21.o0;
import org.json.JSONException;
import org.json.JSONObject;
import rd5.t0;

/* loaded from: classes8.dex */
public class b0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 98;
    public static final String NAME = "removeStorage";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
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
            lVar.a(i16, u(str2, jSONObject2));
            return;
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
            lVar.a(i16, u(str2, jSONObject3));
            return;
        }
        o0 o0Var = (o0) lVar.b(o0.class);
        if (o0Var == null) {
            lVar.a(i16, o("fail:internal error"));
            return;
        }
        int i17 = o0Var.f258278s;
        if (o0.a(i17)) {
            ((t0) t0.f344539d).h(new a0(this, lVar, iOptInt, strOptString), "JsApiRemoveStorage");
        } else if (i17 == 3) {
            JsApiRemoveStorageTask jsApiRemoveStorageTask = new JsApiRemoveStorageTask();
            jsApiRemoveStorageTask.f78463f = C(lVar);
            jsApiRemoveStorageTask.f78464g = iOptInt;
            jsApiRemoveStorageTask.f78465h = strOptString;
            jsApiRemoveStorageTask.d();
            ((t0) t0.f344539d).h(new a0(this, lVar, iOptInt, strOptString), "JsApiRemoveStorage");
        } else {
            JsApiRemoveStorageTask jsApiRemoveStorageTask2 = new JsApiRemoveStorageTask();
            jsApiRemoveStorageTask2.f78463f = C(lVar);
            jsApiRemoveStorageTask2.f78464g = iOptInt;
            jsApiRemoveStorageTask2.f78465h = strOptString;
            jsApiRemoveStorageTask2.d();
        }
        lVar.a(i16, o("ok"));
    }

    public String C(com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        return lVar.getAppId();
    }
}
