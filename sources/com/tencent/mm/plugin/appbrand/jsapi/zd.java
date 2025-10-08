package com.tencent.mm.plugin.appbrand.jsapi;

import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class zd extends f {
    public static final int CTRL_INDEX = 215;
    public static final String NAME = "updatePerfData";

    /* renamed from: g, reason: collision with root package name */
    public static final HashMap f79042g;

    static {
        HashMap map = new HashMap();
        f79042g = map;
        map.put("firstRenderTime", 301);
        map.put("reRenderTime", 302);
        map.put("webview2AppServiceTotalTime", 402);
        map.put("webview2AppServiceDataSize", 403);
        map.put("webview2AppServiceNativeTime", 404);
        map.put("appService2WebviewTotalTime", 405);
        map.put("appService2WebviewDataSize", 406);
        map.put("appService2WebviewNativeTime", 407);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) lVar;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("dataArray");
        if (!com.tencent.mm.plugin.appbrand.performance.h.f((ge.n) yVar.getRuntime()) || jSONArrayOptJSONArray == null) {
            yVar.a(i16, o("fail"));
            return;
        }
        for (int i17 = 0; i17 < jSONArrayOptJSONArray.length(); i17++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i17);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("key");
                String strOptString2 = jSONObjectOptJSONObject.optString("value");
                if (!com.tencent.mm.sdk.platformtools.x8.K0(strOptString)) {
                    Integer num = (Integer) f79042g.get(strOptString);
                    if (num != null) {
                        com.tencent.mm.plugin.appbrand.performance.h.e((ge.n) yVar.getRuntime(), num.intValue(), strOptString2);
                    } else {
                        ge.n nVar = (ge.n) yVar.getRuntime();
                        String str = nVar.f70470m;
                        com.tencent.mm.plugin.appbrand.ui.fa faVar = nVar.M1;
                        if (faVar == null) {
                            nt0.k2.d().c(str + "performance_custom_data", true).i(strOptString, strOptString2);
                        } else {
                            zc1.k0.b(new com.tencent.mm.plugin.appbrand.ui.ca(faVar, strOptString, strOptString2));
                        }
                    }
                }
            }
        }
        yVar.a(i16, o("ok"));
    }
}
