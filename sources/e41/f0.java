package e41;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class f0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 738;
    private static final String NAME = "setBLEMTU";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l service, JSONObject jSONObject, int i16) {
        kotlin.jvm.internal.o.g(service, "service");
        if (jSONObject == null || !jSONObject.has("deviceId") || !jSONObject.has("mtu")) {
            m2.e("MicroMsg.JsApiSetBLEMtu", "setBLEMTU data is null, err", null);
            HashMap map = new HashMap();
            map.put("errCode", 10013);
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            map.put("errno", 101);
            service.a(i16, t("fail:invalid data", map));
            return;
        }
        String appId = service.getAppId();
        kotlin.jvm.internal.o.f(appId, "getAppId(...)");
        m2.j("MicroMsg.JsApiSetBLEMtu", "appId:%s setBLEMTU data %s", appId, jSONObject.toString());
        com.tencent.mm.plugin.appbrand.jsapi.bluetooth.e eVarB = com.tencent.mm.plugin.appbrand.jsapi.bluetooth.b.b(service.getAppId());
        if (eVarB == null) {
            m2.e("MicroMsg.JsApiSetBLEMtu", "bleWorker is null, may not open ble", null);
            HashMap map2 = new HashMap();
            map2.put("errCode", 10000);
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            map2.put("errno", 1500101);
            service.a(i16, t("fail:not init", map2));
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.b(27, 30);
            return;
        }
        if (m41.b.b()) {
            String strOptString = jSONObject.optString("deviceId");
            eVarB.h(strOptString, new i41.l(Integer.valueOf(jSONObject.optInt("mtu")), strOptString), new e0(appId, this, i16, service));
            return;
        }
        m2.e("MicroMsg.JsApiSetBLEMtu", "bleWorker is disable, may not open ble", null);
        HashMap map3 = new HashMap();
        map3.put("errCode", 10001);
        String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
        map3.put("errno", 1500102);
        service.a(i16, t("fail:not available", map3));
        com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.b(27, 32);
    }
}
