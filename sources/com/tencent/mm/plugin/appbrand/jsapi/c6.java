package com.tencent.mm.plugin.appbrand.jsapi;

import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class c6 extends z0 {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "getPermissionBytes";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    public String z(l lVar, JSONObject jSONObject) {
        com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) lVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetPermissionBytes", "invoke jsapi: %s", NAME);
        if (yVar == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetPermissionBytes", "fail:service is nil", null);
            return o("fail:service is nil");
        }
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetPermissionBytes", "fail:data is nil", null);
            return o("fail:data is nil");
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("indexes");
        if (jSONArrayOptJSONArray == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetPermissionBytes", "fail:indexes is nil", null);
            return o("fail:indexes is nil");
        }
        ge.n nVar = yVar.getRuntime() instanceof ge.n ? (ge.n) yVar.getRuntime() : null;
        if (nVar == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetPermissionBytes", "fail:runtime is nil", null);
            return o("fail:runtime is nil");
        }
        ib1.g gVar = nVar.O1;
        if (gVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiGetPermissionBytes", "invoke failed, NULL permissionController with appId:%s", nVar.f70470m);
            return o("fail:internal error");
        }
        byte[] bArrG = gVar.g(yVar, yVar.getAppId(), null);
        if (bArrG == null || bArrG.length <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetPermissionBytes", "fail:ctrlBytes is empty", null);
            return o("fail:ctrlBytes is empty");
        }
        JSONArray jSONArray = new JSONArray();
        int i16 = 0;
        if (jSONArrayOptJSONArray.length() == 0) {
            while (i16 < bArrG.length) {
                jSONArray.put(gVar.c(bArrG, i16));
                i16++;
            }
        } else {
            while (i16 < jSONArrayOptJSONArray.length()) {
                jSONArray.put(gVar.c(bArrG, jSONArrayOptJSONArray.optInt(i16, -1)));
                i16++;
            }
        }
        HashMap map = new HashMap();
        map.put("permissionBytes", jSONArray);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetPermissionBytes", "invoke getPermissionBytes ok", null);
        return r("ok", map);
    }
}
