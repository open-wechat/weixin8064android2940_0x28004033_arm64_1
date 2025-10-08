package e41;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import org.json.JSONObject;
import ph5.c1;

/* loaded from: classes8.dex */
public final class h extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 777;
    public static final String NAME = "getBLEDeviceRSSI";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        if (lVar == null) {
            m2.s("MicroMsg.AppBrand.JsApiGetBLEDeviceRSSI", "env is null", new Object[0]);
            return;
        }
        if (jSONObject == null || !jSONObject.has("deviceId")) {
            m2.s("MicroMsg.AppBrand.JsApiGetBLEDeviceRSSI", "data is null or do not have key: deviceId", new Object[0]);
            Map mapK = c1.k(new oh5.l("errCode", 10013));
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            mapK.put("errno", 101);
            lVar.a(i16, t("fail:invalid data", mapK));
            return;
        }
        String appId = lVar.getAppId();
        m2.j("MicroMsg.AppBrand.JsApiGetBLEDeviceRSSI", "appId: " + appId + ", data: " + jSONObject, new Object[0]);
        com.tencent.mm.plugin.appbrand.jsapi.bluetooth.e eVarB = com.tencent.mm.plugin.appbrand.jsapi.bluetooth.b.b(appId);
        if (eVarB == null) {
            m2.s("MicroMsg.AppBrand.JsApiGetBLEDeviceRSSI", "bleWorker is null", new Object[0]);
            Map mapK2 = c1.k(new oh5.l("errCode", 10000));
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            mapK2.put("errno", 1500101);
            lVar.a(i16, t("fail:not init", mapK2));
            return;
        }
        String strOptString = jSONObject.optString("deviceId");
        if (strOptString != null) {
            eVarB.h(strOptString, new i41.f(), new g(appId, this, i16, lVar));
            return;
        }
        m2.s("MicroMsg.AppBrand.JsApiGetBLEDeviceRSSI", "deviceId is null", new Object[0]);
        Map mapK3 = c1.k(new oh5.l("errCode", 10013));
        String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
        mapK3.put("errno", 101);
        lVar.a(i16, t("fail:invalid data", mapK3));
    }
}
