package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.mm.plugin.appbrand.permission.AppRuntimeApiPermissionBundle;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class d6 extends z0 {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "getPluginPermissionBytes";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    public String z(l lVar, JSONObject jSONObject) {
        AppRuntimeApiPermissionBundle appRuntimeApiPermissionBundle;
        byte[] bArr;
        int iOrdinal;
        com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) lVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetPluginPermissionBytes", "invoke jsapi: %s", NAME);
        Object[] objArr = null;
        if (yVar == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetPluginPermissionBytes", "fail:service is nil", null);
            return o("fail:service is nil");
        }
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetPluginPermissionBytes", "fail:data is nil", null);
            return o("fail:data is nil");
        }
        ge.n nVar = yVar.getRuntime() instanceof ge.n ? (ge.n) yVar.getRuntime() : null;
        if (nVar == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetPluginPermissionBytes", "fail:runtime is nil", null);
            return o("fail:runtime is nil");
        }
        ib1.g gVar = nVar.O1;
        if (gVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiGetPluginPermissionBytes", "invoke failed, NULL permissionController with appId:%s", nVar.f70470m);
            return o("fail:internal error");
        }
        try {
            JSONArray jSONArray = new JSONArray(jSONObject.optString("pluginList"));
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            byte b16 = 0;
            int i16 = 0;
            while (i16 < jSONArray.length()) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i16);
                String strOptString = jSONObjectOptJSONObject.optString("pluginId");
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("indexes");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetPluginPermissionBytes", "pluginId:%s,indexes:%s", strOptString, jSONArrayOptJSONArray);
                if (jSONArrayOptJSONArray == null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetPluginPermissionBytes", "fail:indexes is nil", objArr);
                    return o("fail:indexes is nil");
                }
                int i17 = gVar.f269100b;
                if (i17 == -1) {
                    bArr = new byte[1];
                    bArr[b16] = 1;
                } else if (i17 == -2) {
                    bArr = new byte[1];
                    bArr[b16] = b16;
                } else {
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(strOptString)) {
                        synchronized (gVar.f269105g) {
                            appRuntimeApiPermissionBundle = (AppRuntimeApiPermissionBundle) gVar.f269106h.get(strOptString);
                        }
                        if (appRuntimeApiPermissionBundle != null) {
                            bArr = ((yVar instanceof com.tencent.mm.plugin.appbrand.t8) && ((iOrdinal = gVar.f269099a.c().ordinal()) == 1 || iOrdinal == 2 || iOrdinal == 3)) ? appRuntimeApiPermissionBundle.f82297e : appRuntimeApiPermissionBundle.f82296d;
                        }
                    }
                    bArr = null;
                }
                if (bArr == null || bArr.length <= 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetPluginPermissionBytes", "fail:pluginId:%s ctrlBytes is empty", strOptString);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetPluginPermissionBytes", "pluginId:%s ctrlBytes:%d", strOptString, Integer.valueOf(bArr.length));
                    JSONArray jSONArray2 = new JSONArray();
                    if (jSONArrayOptJSONArray.length() == 0) {
                        for (int i18 = 0; i18 < bArr.length; i18++) {
                            jSONArray2.put(gVar.c(bArr, i18));
                        }
                    } else {
                        for (int i19 = 0; i19 < jSONArrayOptJSONArray.length(); i19++) {
                            jSONArray2.put(gVar.c(bArr, jSONArrayOptJSONArray.optInt(i19, -1)));
                        }
                    }
                    map2.put(strOptString, jSONArray2);
                }
                i16++;
                objArr = null;
                b16 = 0;
            }
            map.put("pluginPermissionMap", map2);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetPluginPermissionBytes", "invoke JsApiGetPluginPermissionBytes ok", null);
            return r("ok", map);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiGetPluginPermissionBytes", "parse pluginList error:%s", e16);
            return o("fail:parse pluginList error");
        }
    }
}
