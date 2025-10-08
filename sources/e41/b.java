package e41;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class b extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 181;
    private static final String NAME = "closeBLEConnection";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.a(91);
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiCloseBLEConnection", "JsApiCloseBLEConnection data is null", null);
            HashMap map = new HashMap();
            map.put("errCode", 10013);
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            map.put("errno", 101);
            lVar.a(i16, t("fail:invalid data", map));
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.b(93, 94);
            return;
        }
        m2.j("MicroMsg.JsApiCloseBLEConnection", "appId:%s closeBLEConnection data %s", lVar.getAppId(), jSONObject.toString());
        com.tencent.mm.plugin.appbrand.jsapi.bluetooth.e eVarB = com.tencent.mm.plugin.appbrand.jsapi.bluetooth.b.b(lVar.getAppId());
        if (eVarB == null) {
            m2.e("MicroMsg.JsApiCloseBLEConnection", "bleWorker is null, may not open ble", null);
            HashMap map2 = new HashMap();
            map2.put("errCode", 10000);
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            map2.put("errno", 1500101);
            lVar.a(i16, t("fail:not init", map2));
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.b(93, 96);
            return;
        }
        if (m41.b.b()) {
            String strOptString = jSONObject.optString("deviceId");
            boolean zOptBoolean = jSONObject.optBoolean("debug", false);
            boolean zOptBoolean2 = jSONObject.optBoolean("mainThread", true);
            i41.a aVar = new i41.a();
            aVar.f286117f = zOptBoolean;
            aVar.f286118g = zOptBoolean2;
            eVarB.h(strOptString, aVar, new a(this, lVar, i16));
            return;
        }
        m2.e("MicroMsg.JsApiCloseBLEConnection", "adapter is null or not enabled!", null);
        HashMap map3 = new HashMap();
        map3.put("errCode", 10001);
        String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
        map3.put("errno", 1500102);
        lVar.a(i16, t("fail:not available", map3));
        com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.b(93, 98);
    }
}
