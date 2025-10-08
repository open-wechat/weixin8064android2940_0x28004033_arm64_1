package l51;

import android.bluetooth.BluetoothAdapter;
import android.content.IntentFilter;
import android.os.Build;
import android.text.TextUtils;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.appbrand.utils.h4;
import com.tencent.mm.plugin.appbrand.utils.x3;
import com.tencent.mm.plugin.appbrand.utils.y;
import com.tencent.mm.plugin.appbrand.v0;
import com.tencent.mm.plugin.appbrand.x0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class g extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 221;
    private static final String NAME = "startBeaconDiscovery";

    /* renamed from: g */
    public v0 f295846g = null;

    /* renamed from: h */
    public c f295847h;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(final com.tencent.mm.plugin.appbrand.jsapi.l lVar, final JSONObject jSONObject, final int i16) {
        m2.j("MicroMsg.JsApiStartBeaconDiscovery", "startBeaconDiscovery data %s", jSONObject);
        if (Build.VERSION.SDK_INT >= 31) {
            y.b(lVar, "android.permission.BLUETOOTH_SCAN", 144, "", "", new x3() { // from class: l51.g$$a
                @Override // com.tencent.mm.plugin.appbrand.utils.x3
                public final void a(h4 h4Var) throws JSONException {
                    String str;
                    String str2;
                    g gVar = this.f295848a;
                    gVar.getClass();
                    m2.j("MicroMsg.JsApiStartBeaconDiscovery", "onRequestPermissionResult, result: %s", h4Var);
                    int iOrdinal = h4Var.ordinal();
                    com.tencent.mm.plugin.appbrand.jsapi.l lVar2 = lVar;
                    int i17 = i16;
                    if (iOrdinal == 0) {
                        str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
                        str2 = str != null ? str : "";
                        String str3 = z.f182616a;
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            jSONObject2.put("errno", 4);
                        } catch (Exception e16) {
                            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
                        }
                        lVar2.a(i17, gVar.u(str2, jSONObject2));
                        return;
                    }
                    if (iOrdinal == 1) {
                        gVar.C(lVar2, jSONObject, i17);
                        return;
                    }
                    if (iOrdinal != 2) {
                        return;
                    }
                    str = TextUtils.isEmpty(null) ? "fail:system permission denied" : null;
                    str2 = str != null ? str : "";
                    String str4 = z.f182616a;
                    JSONObject jSONObject3 = new JSONObject();
                    try {
                        jSONObject3.put("errno", 3);
                    } catch (Exception e17) {
                        m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
                    }
                    lVar2.a(i17, gVar.u(str2, jSONObject3));
                }
            });
        } else {
            C(lVar, jSONObject, i16);
        }
    }

    public final void C(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        UUID[] uuidArr;
        boolean z16;
        h65.b bVarC;
        if (jSONObject.has("uuids")) {
            try {
                JSONArray jSONArray = new JSONArray(jSONObject.optString("uuids"));
                uuidArr = new UUID[jSONArray.length()];
                for (int i17 = 0; i17 < jSONArray.length(); i17++) {
                    try {
                        uuidArr[i17] = UUID.fromString(jSONArray.getString(i17));
                    } catch (JSONException unused) {
                        m2.e("MicroMsg.JsApiStartBeaconDiscovery", "get uuid error!", null);
                        if (uuidArr != null) {
                        }
                        m2.e("MicroMsg.JsApiStartBeaconDiscovery", "serviceUuids is empty", null);
                        HashMap map = new HashMap();
                        map.put("errCode", 11006);
                        lVar.a(i16, r("fail:invalid data", map));
                        return;
                    }
                }
            } catch (JSONException unused2) {
                uuidArr = null;
            }
        } else {
            uuidArr = null;
        }
        if (uuidArr != null || uuidArr.length <= 0) {
            m2.e("MicroMsg.JsApiStartBeaconDiscovery", "serviceUuids is empty", null);
            HashMap map2 = new HashMap();
            map2.put("errCode", 11006);
            lVar.a(i16, r("fail:invalid data", map2));
            return;
        }
        String appId = lVar.getAppId();
        String appId2 = lVar.getAppId();
        Map map3 = e.f295843a;
        d dVar = (d) ((ConcurrentHashMap) map3).get(appId2);
        if (dVar == null) {
            m2.j("MicroMsg.JsApiStartBeaconDiscovery", "beaconWorker init", null);
            dVar = new d();
            ((ConcurrentHashMap) map3).put(appId, dVar);
            if (e.f295844b == null) {
                m2.j("MicroMsg.BeaconManager", "bluetoothStateListener init", null);
                e.f295844b = new a();
                a3.f181960a.registerReceiver(e.f295844b, new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED"));
            }
        }
        if (this.f295847h == null) {
            m2.j("MicroMsg.JsApiStartBeaconDiscovery", "onBeaconScanCallback init", null);
            this.f295847h = new h(this, lVar);
        }
        if (this.f295846g == null) {
            m2.j("MicroMsg.JsApiStartBeaconDiscovery", "listener init", null);
            this.f295846g = new i(this, lVar);
            x0.a(lVar.getAppId(), this.f295846g);
        }
        dVar.f295837c = uuidArr;
        dVar.f295838d = this.f295847h;
        m2.j("MicroMsg.BeaconManager", "BeaconWorker:%d start", Integer.valueOf(dVar.hashCode()));
        synchronized (dVar) {
            z16 = dVar.f295839e;
        }
        if (z16) {
            m2.j("MicroMsg.BeaconManager", "BeaconWorker:%d, already start", Integer.valueOf(dVar.hashCode()));
            bVarC = h65.j.c(11003, "fail:already start");
        } else if (eo.h.a(18)) {
            m2.e("MicroMsg.BeaconManager", "API version is below 18!", null);
            bVarC = h65.j.c(Integer.valueOf(CdnLogic.kMediaTypeExposeImage), "fail:not support");
        } else {
            BluetoothAdapter bluetoothAdapter = dVar.f295835a;
            if (bluetoothAdapter == null) {
                m2.e("MicroMsg.BeaconManager", "bluetoothAdapter is null!", null);
                bVarC = h65.j.c(11001, "fail:bluetooth service is unavailable");
            } else if (!bluetoothAdapter.isEnabled()) {
                m2.e("MicroMsg.BeaconManager", "bluetoothAdapter is not enabled!", null);
                bVarC = h65.j.c(11001, "fail:bluetooth service is unavailable");
            } else if (dVar.f295835a.isDiscovering()) {
                m2.e("MicroMsg.BeaconManager", "bluetoothAdapter is Discovering!", null);
                bVarC = h65.j.c(11003, "fail:already start");
            } else {
                ((ConcurrentHashMap) dVar.f295836b).clear();
                m2.j("MicroMsg.BeaconManager", "[BluetoothTrace] start scan", null);
                m2.n("MicroMsg.BeaconManager", new Throwable(), "[BluetoothTrace] ble scan stacktrace", new Object[0]);
                BluetoothAdapter bluetoothAdapter2 = dVar.f295835a;
                BluetoothAdapter.LeScanCallback leScanCallback = dVar.f295842h;
                ArrayList arrayList = new ArrayList();
                arrayList.add(leScanCallback);
                Collections.reverse(arrayList);
                boolean zBooleanValue = ((Boolean) ie0.a.k(bluetoothAdapter2, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/jsapi/ibeacon/BeaconManager$BeaconWorker", "start", "()Lcom/tencent/mm/vending/tuple/Tuple2;", "android/bluetooth/BluetoothAdapter", "startLeScan", "(Landroid/bluetooth/BluetoothAdapter$LeScanCallback;)Z")).booleanValue();
                m2.j("MicroMsg.BeaconManager", "startLeScan:%b", Boolean.valueOf(zBooleanValue));
                if (zBooleanValue) {
                    dVar.f295839e = true;
                    bVarC = h65.j.c(0, "");
                } else {
                    bVarC = h65.j.c(11005, "fail:system error");
                }
            }
        }
        HashMap map4 = new HashMap();
        map4.put("errCode", bVarC.a(0));
        lVar.a(i16, r(((Integer) bVarC.a(0)).intValue() == 0 ? "ok" : (String) bVarC.a(1), map4));
    }
}
