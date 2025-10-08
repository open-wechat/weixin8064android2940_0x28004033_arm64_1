package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class e0 extends b {
    public static final int CTRL_INDEX = 37;
    public static final String NAME = "getLocation";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.lbs.b
    public void D(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        String strOptString = jSONObject.optString("type", "wgs84");
        boolean z16 = x8.f182599a;
        if (strOptString == null) {
            strOptString = "";
        }
        String strTrim = strOptString.trim();
        if (x8.K0(strTrim)) {
            strTrim = "wgs84";
        }
        boolean zOptBoolean = jSONObject.optBoolean("altitude", false);
        m2.j("MicroMsg.JsApiGetLocation", "getLocation data:%s", jSONObject);
        if (!"wgs84".equals(strTrim) && !"gcj02".equals(strTrim)) {
            m2.e("MicroMsg.JsApiGetLocation", "doGeoLocation fail, unsupported type = %s", strTrim);
            HashMap map = new HashMap(1);
            map.put("errCode", -1);
            lVar.a(i16, r("fail:invalid data", map));
            return;
        }
        if (!C(lVar)) {
            HashMap map2 = new HashMap(1);
            map2.put("errCode", -2);
            lVar.a(i16, r("fail:system permission denied", map2));
            return;
        }
        F(lVar);
        Bundle bundleH = H(lVar, jSONObject);
        cd1.c cVar = (cd1.c) lVar.B(cd1.c.class);
        if (cVar != null) {
            ((se.e) cVar).b(strTrim, G(lVar, new d0(this, lVar, strTrim, zOptBoolean, i16)), bundleH);
        }
    }

    public void E(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, String str, cd1.a aVar) {
    }

    public void F(com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
    }

    public cd1.b G(com.tencent.mm.plugin.appbrand.jsapi.l lVar, cd1.b bVar) {
        return bVar;
    }

    public Bundle H(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject) {
        Bundle bundle = new Bundle();
        boolean zOptBoolean = jSONObject.optBoolean("isHighAccuracy", false);
        int iOptInt = jSONObject.optInt("highAccuracyExpireTime", 3000);
        bundle.putBoolean("isHighAccuracy", zOptBoolean);
        bundle.putInt("highAccuracyExpireTime", iOptInt);
        bundle.putBoolean("useCache", lVar.getAppState() != r11.b.FOREGROUND);
        return bundle;
    }
}
