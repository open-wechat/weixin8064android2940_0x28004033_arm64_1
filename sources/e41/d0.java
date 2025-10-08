package e41;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class d0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 185;
    private static final String NAME = "readBLECharacteristicValue";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.a(41);
        Integer numValueOf = null;
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiReadBLECharacteristicValue", "JsApiReadBLECharacteristicValue data is null", null);
            HashMap map = new HashMap();
            map.put("errCode", 10013);
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            map.put("errno", 101);
            lVar.a(i16, t("fail:invalid data", map));
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.b(43, 44);
            return;
        }
        m2.j("MicroMsg.JsApiReadBLECharacteristicValue", "appId:%s readBLECharacteristicValue data %s", lVar.getAppId(), jSONObject.toString());
        com.tencent.mm.plugin.appbrand.jsapi.bluetooth.e eVarB = com.tencent.mm.plugin.appbrand.jsapi.bluetooth.b.b(lVar.getAppId());
        if (eVarB == null) {
            m2.e("MicroMsg.JsApiReadBLECharacteristicValue", "bleWorker is null, may not open ble", null);
            HashMap map2 = new HashMap();
            map2.put("errCode", 10000);
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            map2.put("errno", 1500101);
            lVar.a(i16, t("fail:not init", map2));
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.b(43, 46);
            return;
        }
        if (!m41.b.b()) {
            m2.e("MicroMsg.JsApiReadBLECharacteristicValue", "adapter is null or not enabled!", null);
            HashMap map3 = new HashMap();
            map3.put("errCode", 10001);
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            map3.put("errno", 1500102);
            lVar.a(i16, t("fail:not available", map3));
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.b(43, 48);
            return;
        }
        String strOptString = jSONObject.optString("deviceId");
        String strOptString2 = jSONObject.optString("serviceId");
        String strOptString3 = jSONObject.optString("characteristicId");
        if (jSONObject.has("handle")) {
            try {
                numValueOf = Integer.valueOf(jSONObject.getInt("handle"));
            } catch (Exception unused) {
            }
        }
        boolean zOptBoolean = jSONObject.optBoolean("debug", false);
        boolean zOptBoolean2 = jSONObject.optBoolean("mainThread", false);
        i41.k kVar = new i41.k(strOptString2, strOptString3, numValueOf);
        kVar.f286117f = zOptBoolean;
        kVar.f286118g = zOptBoolean2;
        eVarB.h(strOptString, kVar, new c0(this, lVar, i16));
    }
}
