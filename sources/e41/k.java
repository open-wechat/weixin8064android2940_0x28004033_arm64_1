package e41;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class k extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 175;
    private static final String NAME = "getBluetoothAdapterState";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.a(126);
        m2.j("MicroMsg.JsApiGetBluetoothAdapterState", "appId:%s getBluetoothAdapterState", lVar.getAppId());
        com.tencent.mm.plugin.appbrand.jsapi.bluetooth.e eVarB = com.tencent.mm.plugin.appbrand.jsapi.bluetooth.b.b(lVar.getAppId());
        if (eVarB == null) {
            m2.e("MicroMsg.JsApiGetBluetoothAdapterState", "bleWorker is null, may not open ble", null);
            HashMap map = new HashMap();
            map.put("errCode", 10000);
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            map.put("errno", 1500101);
            lVar.a(i16, t("fail:not init", map));
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.b(128, 130);
            return;
        }
        boolean zB = m41.b.b();
        g41.c cVarI = eVarB.i();
        boolean z16 = cVarI != null ? cVarI.f236003b.f295657e.get() : false;
        m2.j("MicroMsg.JsApiGetBluetoothAdapterState", "availableState : " + zB + ",discoveringState : " + z16, null);
        HashMap map2 = new HashMap();
        map2.put("available", Boolean.valueOf(zB));
        map2.put("discovering", Boolean.valueOf(z16));
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        map2.put("errno", 0);
        lVar.a(i16, t("ok", map2));
        com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.a(127);
    }
}
