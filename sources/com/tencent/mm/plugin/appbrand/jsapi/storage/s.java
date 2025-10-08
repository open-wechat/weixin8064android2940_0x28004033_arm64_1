package com.tencent.mm.plugin.appbrand.jsapi.storage;

import com.tencent.mm.plugin.appbrand.appstorage.z1;
import h21.o0;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class s extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 113;
    public static final String NAME = "getStorageInfo";

    public static void C(s sVar, List list, int i16, int i17, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i18) {
        sVar.getClass();
        HashMap map = new HashMap();
        map.put("keys", list);
        map.put("currentSize", Integer.valueOf(i16));
        map.put("limitSize", Integer.valueOf(i17));
        lVar.a(i18, sVar.r("ok", map));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        int iOptInt = jSONObject.optInt("storageId", 0);
        if (z1.c(iOptInt)) {
            lVar.a(i16, o("fail:nonexistent storage space"));
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        WeakReference weakReference = new WeakReference(lVar);
        o0 o0Var = (o0) lVar.b(o0.class);
        int i17 = o0Var.f258278s;
        String str = o0Var.f258280u;
        if (i17 != 1) {
            ot4.d.b(new q(this, weakReference, i17, str, iOptInt, i16, jCurrentTimeMillis, o0Var), "JsApiGetStorageInfo");
            return;
        }
        JsApiGetStorageInfoTask jsApiGetStorageInfoTask = new JsApiGetStorageInfoTask();
        jsApiGetStorageInfoTask.f78446f = D(lVar);
        jsApiGetStorageInfoTask.f78447g = iOptInt;
        jsApiGetStorageInfoTask.f78451n = new r(this, jsApiGetStorageInfoTask, weakReference, i16, jCurrentTimeMillis, o0Var);
        jsApiGetStorageInfoTask.d();
    }

    public String D(com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        return lVar.getAppId();
    }
}
