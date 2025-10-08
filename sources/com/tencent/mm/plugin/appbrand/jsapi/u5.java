package com.tencent.mm.plugin.appbrand.jsapi;

import android.text.TextUtils;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class u5 extends z0 {
    public static final int CTRL_INDEX = 527;
    public static final String NAME = "getABTestConfig";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    public String z(l lVar, JSONObject jSONObject) {
        com.tencent.mm.storage.c cVar = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetABTestConfig", "JSONObject = " + jSONObject, null);
        if (jSONObject.optString("experimentType").equals("BatchGetExpt")) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("experimentIds");
            if (jSONArrayOptJSONArray == null) {
                return o("fail:experimentIds is empty");
            }
            HashMap map = new HashMap();
            for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                try {
                    map.put(jSONArrayOptJSONArray.getString(i16), ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ia(jSONArrayOptJSONArray.getString(i16), ""));
                } catch (JSONException unused) {
                }
            }
            HashMap map2 = new HashMap();
            map2.put("testConfig", map);
            return r("ok", map2);
        }
        String strOptString = jSONObject.optString("experimentId");
        boolean zEquals = "Expt".equals(jSONObject.optString("experimentType"));
        if (TextUtils.isEmpty(strOptString)) {
            return o("fail:experimentId is empty");
        }
        if (zEquals) {
            HashMap map3 = new HashMap();
            map3.put("testConfig", qy1.d.g().j(strOptString, "", true, true));
            return r("ok", map3);
        }
        HashMap map4 = new HashMap();
        ((g40.e) ((h40.e) bv4.n0.c(h40.e.class))).getClass();
        if (strOptString == null || strOptString.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCNewABTest", "get ABTestItem by layerId failed, id is null.", strOptString);
        } else if (!((vg0.c) rg0.j1.p().a()).a()) {
            com.tencent.mm.model.newabtest.s sVar = (com.tencent.mm.model.newabtest.s) bv4.n0.c(com.tencent.mm.model.newabtest.s.class);
            sVar.getClass();
            if (!(strOptString.length() == 0)) {
                cVar = new com.tencent.mm.storage.c();
                cVar.field_layerId = strOptString;
                sVar.requireAccountInitialized();
                com.tencent.mm.sdk.platformtools.r4 r4VarAa = sVar.aa();
                kotlin.jvm.internal.o.f(r4VarAa, "<get-MMKV>(...)");
                String str = "layer_" + cVar.field_layerId;
                cVar.field_rawXML = r4VarAa.getString(str + "_rawXML", "");
                cVar.field_startTime = r4VarAa.getLong(str + "_startTime", com.tencent.mm.sdk.platformtools.x8.i1());
                cVar.field_endTime = r4VarAa.getLong(str + "_endTime", com.tencent.mm.sdk.platformtools.x8.i1());
            }
        } else if (rg0.j1.i().f345513a.f345603d && rg0.j1.b().f345558p) {
            cVar = com.tencent.mm.model.newabtest.a0.da().G0(strOptString);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.IPCNewABTest", "kernel or account not ready.", null);
        }
        map4.put("testConfig", (cVar == null || !cVar.isValid()) ? new HashMap(0) : cVar.y0());
        return r("ok", map4);
    }
}
