package e41;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class k0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 177;
    private static final String NAME = "stopBluetoothDevicesDiscovery";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.a(101);
        String appId = lVar.getAppId();
        Object[] objArr = new Object[2];
        objArr[0] = appId;
        Object obj = jSONObject;
        if (jSONObject == null) {
            obj = "";
        }
        objArr[1] = obj;
        m2.j("MicroMsg.JsApiStopBluetoothDevicesDiscovery", "appId:%s stopBluetoothDevicesDiscovery data:%s", objArr);
        com.tencent.mm.plugin.appbrand.jsapi.bluetooth.e eVarB = com.tencent.mm.plugin.appbrand.jsapi.bluetooth.b.b(appId);
        if (eVarB == null) {
            m2.e("MicroMsg.JsApiStopBluetoothDevicesDiscovery", "bleWorker is null, may not open ble", null);
            HashMap map = new HashMap();
            map.put("errCode", 10000);
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            map.put("errno", 1500101);
            lVar.a(i16, t("fail:not init", map));
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.b(103, 106);
            return;
        }
        if (!m41.b.b()) {
            m2.e("MicroMsg.JsApiStopBluetoothDevicesDiscovery", "adapter is null or not enabled!", null);
            HashMap map2 = new HashMap();
            map2.put("errCode", 10001);
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            map2.put("errno", 1500102);
            lVar.a(i16, t("fail:not available", map2));
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.b(103, 108);
            return;
        }
        g41.c cVarI = eVarB.i();
        k41.m mVarD = cVarI != null ? cVarI.f236003b.d() : k41.m.f286145f;
        m2.j("MicroMsg.JsApiStopBluetoothDevicesDiscovery", "stopBleScan result:%s", mVarD);
        HashMap map3 = new HashMap();
        if (mVarD.f286164a != 0) {
            map3.put("isDiscovering", Boolean.FALSE);
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            map3.put("errno", 1510000);
            lVar.a(i16, t("fail", map3));
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.a(103);
            return;
        }
        map3.put("isDiscovering", Boolean.FALSE);
        String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
        map3.put("errno", 0);
        lVar.a(i16, t("ok", map3));
        com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.a(102);
        b0.u(lVar, true, false);
    }
}
