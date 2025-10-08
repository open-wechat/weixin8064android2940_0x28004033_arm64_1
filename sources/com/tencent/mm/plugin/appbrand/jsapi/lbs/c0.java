package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class c0 extends y {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.lbs.y, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        t8 t8Var = (t8) lVar;
        cd1.a aVarC = ((se.e) ((cd1.c) t8Var.B(cd1.c.class))).c("wgs84", 600000);
        HashMap map = new HashMap(2);
        if (aVarC != null) {
            map.put("latitude", Double.valueOf(aVarC.f22952a));
            map.put("longitude", Double.valueOf(aVarC.f22953b));
            m2.j("MicroMsg.JsApiGetLastLocationCacheWC", "getLocationCache latitude:%f, longitude:%f", Double.valueOf(aVarC.f22952a), Double.valueOf(aVarC.f22953b));
        } else {
            JsApiGetLastLocationCacheWC$LocationData jsApiGetLastLocationCacheWC$LocationData = (JsApiGetLastLocationCacheWC$LocationData) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, new IPCVoid(), a0.class);
            map.put("latitude", Double.valueOf(jsApiGetLastLocationCacheWC$LocationData.f76602d));
            map.put("longitude", Double.valueOf(jsApiGetLastLocationCacheWC$LocationData.f76603e));
            m2.j("MicroMsg.JsApiGetLastLocationCacheWC", "GetLastLocationCacheTask latitude:%f, longitude:%f", Double.valueOf(jsApiGetLastLocationCacheWC$LocationData.f76602d), Double.valueOf(jsApiGetLastLocationCacheWC$LocationData.f76603e));
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        map.put("errno", 0);
        t8Var.a(i16, t("ok", map));
    }
}
