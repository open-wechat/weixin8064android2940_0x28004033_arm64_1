package e41;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class e extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 180;
    private static final String NAME = "createBLEConnection";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.a(25);
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiCreateBLEConnection", "createBLEConnection data is null, err", null);
            HashMap map = new HashMap();
            map.put("errCode", 10013);
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            map.put("errno", 101);
            lVar.a(i16, t("fail:invalid data", map));
            return;
        }
        String appId = lVar.getAppId();
        m2.j("MicroMsg.JsApiCreateBLEConnection", "appId:%s createBLEConnection data %s", appId, jSONObject.toString());
        com.tencent.mm.plugin.appbrand.jsapi.bluetooth.e eVarB = com.tencent.mm.plugin.appbrand.jsapi.bluetooth.b.b(lVar.getAppId());
        if (eVarB == null) {
            m2.e("MicroMsg.JsApiCreateBLEConnection", "bleWorker is null, may not open ble", null);
            HashMap map2 = new HashMap();
            map2.put("errCode", 10000);
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            map2.put("errno", 1500101);
            lVar.a(i16, t("fail:not init", map2));
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.b(27, 30);
            return;
        }
        if (!m41.b.b()) {
            m2.e("MicroMsg.JsApiCreateBLEConnection", "bleWorker is disable, may not open ble", null);
            HashMap map3 = new HashMap();
            map3.put("errCode", 10001);
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            map3.put("errno", 1500102);
            lVar.a(i16, t("fail:not available", map3));
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.b(27, 32);
            return;
        }
        boolean zOptBoolean = jSONObject.optBoolean("debug", false);
        boolean zOptBoolean2 = jSONObject.optBoolean("mainThread", true);
        boolean zOptBoolean3 = jSONObject.optBoolean("autoConnect", false);
        String strOptString = jSONObject.optString("transport", "LE");
        long jOptLong = jSONObject.optLong("discoverDelay", 0L);
        String strOptString2 = jSONObject.optString("connectionPriority", null);
        String strOptString3 = jSONObject.optString("deviceId");
        boolean zOptBoolean4 = jSONObject.optBoolean("doDiscover", true);
        m2.j("MicroMsg.JsApiCreateBLEConnection", "deviceId: %s, doDiscover: %b", strOptString3, Boolean.valueOf(zOptBoolean4));
        i41.d dVar = new i41.d(strOptString3);
        dVar.f286117f = zOptBoolean;
        dVar.f286118g = zOptBoolean2;
        dVar.f266666o = zOptBoolean3;
        dVar.f266667p = strOptString;
        dVar.f266668q = jOptLong;
        dVar.f266669r = strOptString2;
        dVar.f266670s = zOptBoolean4;
        eVarB.h(strOptString3, dVar, new d(this, appId, lVar, i16, strOptString3));
    }

    public void C(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str, boolean z16) {
    }
}
