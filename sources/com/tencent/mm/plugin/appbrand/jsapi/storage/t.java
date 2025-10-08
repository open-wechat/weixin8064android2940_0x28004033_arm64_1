package com.tencent.mm.plugin.appbrand.jsapi.storage;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.appstorage.x1;
import com.tencent.mm.plugin.appbrand.appstorage.z1;
import com.tencent.mm.plugin.appbrand.jsapi.z0;
import com.tencent.mm.sdk.platformtools.m2;
import h21.o0;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class t extends z0 {
    public static final int CTRL_INDEX = 113;
    public static final String NAME = "getStorageInfoSync";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    public String z(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject) throws JSONException {
        ArrayList arrayList;
        int i16;
        int iCeil;
        int iCeil2;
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
        if (!lVar.isRunning() || TextUtils.isEmpty(lVar.getAppId())) {
            m2.e("Luggage.FULL.JsApiGetStorageInfoSync", "invoke with storageId(%s) but service destroyed", Integer.valueOf(iOptInt));
            return "fail:internal error";
        }
        HashMap map = new HashMap();
        long jCurrentTimeMillis = System.currentTimeMillis();
        o0 o0Var = (o0) lVar.b(o0.class);
        int i17 = o0Var.f258278s;
        String str3 = o0Var.f258280u;
        if (i17 != 1) {
            Object[] objArrP = ((com.tencent.mm.plugin.appbrand.luggage.customize.b) ((vd.a) uc.f.a(vd.a.class))).b(lVar.getAppId(), i17, str3).p(iOptInt, lVar.getAppId());
            arrayList = (ArrayList) objArrP[0];
            iCeil = (int) Math.ceil(((Integer) objArrP[1]).doubleValue() / 1000.0d);
            i16 = 2;
            iCeil2 = (int) Math.ceil(((Integer) objArrP[2]).doubleValue() / 1000.0d);
        } else {
            JsApiGetStorageInfoTask jsApiGetStorageInfoTask = new JsApiGetStorageInfoTask();
            jsApiGetStorageInfoTask.f78446f = lVar.getAppId();
            jsApiGetStorageInfoTask.f78447g = iOptInt;
            jsApiGetStorageInfoTask.e();
            arrayList = jsApiGetStorageInfoTask.f78448h;
            int i18 = jsApiGetStorageInfoTask.f78449i;
            int i19 = jsApiGetStorageInfoTask.f78450m;
            i16 = 1;
            iCeil = i18;
            iCeil2 = i19;
        }
        x1.a(i16, 3, iCeil * 1000, arrayList != null ? arrayList.size() : 0, System.currentTimeMillis() - jCurrentTimeMillis, o0Var);
        map.put("keys", arrayList);
        map.put("currentSize", Integer.valueOf(iCeil));
        map.put("limitSize", Integer.valueOf(iCeil2));
        return r("ok", map);
    }
}
