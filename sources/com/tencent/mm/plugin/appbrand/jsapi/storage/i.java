package com.tencent.mm.plugin.appbrand.jsapi.storage;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.appstorage.z1;
import com.tencent.mm.plugin.appbrand.jsapi.z0;
import com.tencent.mm.sdk.platformtools.m2;
import h21.o0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class i extends z0 {
    public static final int CTRL_INDEX = 18;
    public static final String NAME = "clearStorageSync";

    public final String B(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        o0 o0Var = (o0) lVar.b(o0.class);
        ((com.tencent.mm.plugin.appbrand.luggage.customize.b) ((vd.a) uc.f.a(vd.a.class))).b(lVar.getAppId(), o0Var.f258278s, o0Var.f258280u).b(i16, lVar.getAppId());
        return o("ok");
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    public String z(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject) throws JSONException {
        int i16 = ((o0) lVar.b(o0.class)).f258278s;
        int iOptInt = jSONObject.optInt("storageId", 0);
        if (z1.c(iOptInt)) {
            String str = TextUtils.isEmpty(null) ? "fail:nonexistent storage space" : null;
            if (str == null) {
                str = "";
            }
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 800001);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            return u(str, jSONObject2);
        }
        if (o0.a(i16)) {
            return B(lVar, iOptInt);
        }
        if (i16 != 3) {
            JsApiClearStorageTask jsApiClearStorageTask = new JsApiClearStorageTask();
            jsApiClearStorageTask.f78444f = lVar.getAppId();
            jsApiClearStorageTask.f78445g = iOptInt;
            jsApiClearStorageTask.e();
            return o("ok");
        }
        JsApiClearStorageTask jsApiClearStorageTask2 = new JsApiClearStorageTask();
        jsApiClearStorageTask2.f78444f = lVar.getAppId();
        jsApiClearStorageTask2.f78445g = iOptInt;
        jsApiClearStorageTask2.e();
        o("ok");
        return B(lVar, iOptInt);
    }
}
