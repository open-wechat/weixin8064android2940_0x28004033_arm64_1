package e41;

import android.os.Build;
import android.os.ParcelUuid;
import android.text.TextUtils;
import com.tencent.mapsdk.internal.cm;
import com.tencent.mm.plugin.appbrand.jsapi.bluetooth.sdk.scan.ScanFilterCompat;
import com.tencent.mm.plugin.appbrand.utils.h4;
import com.tencent.mm.plugin.appbrand.utils.x3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class g0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 176;
    private static final String NAME = "startBluetoothDevicesDiscovery";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(final com.tencent.mm.plugin.appbrand.jsapi.l lVar, final JSONObject jSONObject, final int i16) throws JSONException {
        com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.a(11);
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiStartBluetoothDevicesDiscovery", "startBluetoothDevicesDiscovery data is null", null);
            HashMap map = new HashMap();
            map.put("errCode", 10013);
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            map.put("errno", 101);
            lVar.a(i16, t("fail:invalid data", map));
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.b(13, 14);
            return;
        }
        m2.j("MicroMsg.JsApiStartBluetoothDevicesDiscovery", "appId:%s startBluetoothDevicesDiscovery data:%s", lVar.getAppId(), jSONObject);
        final com.tencent.mm.plugin.appbrand.jsapi.bluetooth.e eVarB = com.tencent.mm.plugin.appbrand.jsapi.bluetooth.b.b(lVar.getAppId());
        if (eVarB == null) {
            m2.e("MicroMsg.JsApiStartBluetoothDevicesDiscovery", "bleWorker is null, may not open ble", null);
            HashMap map2 = new HashMap();
            map2.put("errCode", 10000);
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            map2.put("errno", 1500101);
            lVar.a(i16, t("fail:not init", map2));
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.b(13, 16);
            return;
        }
        if (m41.b.b()) {
            if (Build.VERSION.SDK_INT >= 31) {
                com.tencent.mm.plugin.appbrand.utils.y.b(lVar, "android.permission.BLUETOOTH_SCAN", 144, "", "", new x3() { // from class: e41.g0$$a
                    @Override // com.tencent.mm.plugin.appbrand.utils.x3
                    public final void a(h4 h4Var) throws JSONException {
                        String str3;
                        String str4;
                        g0 g0Var = this.f218409a;
                        g0Var.getClass();
                        m2.j("MicroMsg.JsApiStartBluetoothDevicesDiscovery", "onRequestPermissionResult, result: %s", h4Var);
                        int iOrdinal = h4Var.ordinal();
                        com.tencent.mm.plugin.appbrand.jsapi.l lVar2 = lVar;
                        int i17 = i16;
                        if (iOrdinal == 0) {
                            str3 = TextUtils.isEmpty(null) ? "fail:internal error" : null;
                            str4 = str3 != null ? str3 : "";
                            String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                            JSONObject jSONObject2 = new JSONObject();
                            try {
                                jSONObject2.put("errno", 4);
                            } catch (Exception e16) {
                                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
                            }
                            lVar2.a(i17, g0Var.u(str4, jSONObject2));
                            return;
                        }
                        if (iOrdinal == 1) {
                            g0Var.C(lVar2, jSONObject, i17, eVarB);
                            return;
                        }
                        if (iOrdinal != 2) {
                            return;
                        }
                        str3 = TextUtils.isEmpty(null) ? "fail:system permission denied" : null;
                        str4 = str3 != null ? str3 : "";
                        String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                        JSONObject jSONObject3 = new JSONObject();
                        try {
                            jSONObject3.put("errno", 3);
                        } catch (Exception e17) {
                            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
                        }
                        lVar2.a(i17, g0Var.u(str4, jSONObject3));
                    }
                });
                return;
            } else {
                C(lVar, jSONObject, i16, eVarB);
                return;
            }
        }
        m2.e("MicroMsg.JsApiStartBluetoothDevicesDiscovery", "adapter is null or not enabled!", null);
        HashMap map3 = new HashMap();
        map3.put("errCode", 10001);
        String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
        map3.put("errno", 1500102);
        lVar.a(i16, t("fail:not available", map3));
        com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.b(13, 18);
    }

    public final void C(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16, com.tencent.mm.plugin.appbrand.jsapi.bluetooth.e eVar) throws JSONException {
        boolean zOptBoolean = jSONObject.optBoolean("allowDuplicatesKey");
        int iOptInt = jSONObject.optInt("interval");
        String strOptString = jSONObject.optString("powerLevel", oa.b.MEDIUM);
        ArrayList arrayList = null;
        m2.j("MicroMsg.Ble.BleConfig", "isDefaultRefreshCache, defaultRefreshCache: " + g41.b.f235996g, null);
        boolean zOptBoolean2 = jSONObject.optBoolean("refreshCache", g41.b.f235996g);
        boolean zOptBoolean3 = jSONObject.optBoolean("scanWorkaround", true);
        if (jSONObject.has(cm.a_)) {
            ArrayList arrayList2 = new ArrayList();
            try {
                JSONArray jSONArray = new JSONArray(jSONObject.optString(cm.a_));
                for (int i17 = 0; i17 < jSONArray.length(); i17++) {
                    arrayList2.add(new ScanFilterCompat(null, null, ParcelUuid.fromString(jSONArray.getString(i17).toUpperCase()), null, null, null, null, -1, null, null, null));
                }
                arrayList = arrayList2;
            } catch (Exception unused) {
                m2.e("MicroMsg.JsApiStartBluetoothDevicesDiscovery", "get uuid error!", null);
                HashMap map = new HashMap();
                map.put("isDiscovering", Boolean.FALSE);
                map.put("errCode", Integer.valueOf(CodecError.CONFIG_SURFACE_NOT_VALID));
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                map.put("errno", 101);
                lVar.a(i16, t("fail:no service", map));
                com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.a(13);
                return;
            }
        }
        g41.a aVar = new g41.a();
        aVar.f235990a = iOptInt;
        aVar.f235991b = zOptBoolean;
        aVar.f235992c = strOptString;
        aVar.f235993d = zOptBoolean2;
        aVar.f235994e = zOptBoolean3;
        g41.b bVar = new g41.b(aVar);
        if (eVar.i() != null) {
            m2.j("MicroMsg.Ble.BleManager", "initBleConfig:%s", bVar);
            synchronized (g41.b.class) {
                g41.b.f235995f = bVar;
            }
        }
        h0 h0Var = new h0(this, lVar, i16);
        i0 i0Var = new i0(this, lVar);
        g41.c cVarI = eVar.i();
        if (cVarI != null) {
            l41.i iVar = cVarI.f236003b;
            synchronized (iVar) {
                l41.h hVar = new l41.h(h0Var, arrayList, i0Var);
                iVar.f295663k = hVar;
                iVar.c(hVar);
            }
        }
        b0.u(lVar, true, true);
    }
}
