package e41;

import android.os.Build;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.utils.h4;
import com.tencent.mm.plugin.appbrand.utils.x3;
import com.tencent.mm.plugin.appbrand.x0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class t extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 173;
    public static final String NAME = "openBluetoothAdapter";

    /* renamed from: g */
    public boolean f218438g = false;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(final com.tencent.mm.plugin.appbrand.jsapi.l lVar, final JSONObject jSONObject, final int i16) throws JSONException {
        com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.a(0);
        String appId = lVar.getAppId();
        m2.j("MicroMsg.JsApiOpenBluetoothAdapter", "appid:%s openBluetoothAdapter!", appId);
        if (Build.VERSION.SDK_INT < 31) {
            C(lVar, jSONObject, i16, appId);
        } else if (this.f218438g) {
            D(ue.u.b(lVar.getF139119d(), lVar, "android.permission.BLUETOOTH_CONNECT") ? h4.f85215e : h4.f85216f, lVar, jSONObject, i16);
        } else {
            com.tencent.mm.plugin.appbrand.utils.y.b(lVar, "android.permission.BLUETOOTH_CONNECT", 144, "", "", new x3() { // from class: e41.t$$a
                @Override // com.tencent.mm.plugin.appbrand.utils.x3
                public final void a(h4 h4Var) throws JSONException {
                    t tVar = this.f218439a;
                    tVar.getClass();
                    m2.j("MicroMsg.JsApiOpenBluetoothAdapter", "onRequestPermissionResult, result: %s", h4Var);
                    tVar.f218438g = true;
                    tVar.D(h4Var, lVar, jSONObject, i16);
                }
            });
        }
    }

    public final void C(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16, String str) throws JSONException {
        k41.m mVar;
        u uVar = new u(this, lVar);
        v vVar = new v(this, lVar);
        w wVar = new w(this, lVar);
        x xVar = new x(this, lVar);
        Map map = com.tencent.mm.plugin.appbrand.jsapi.bluetooth.b.f75542a;
        synchronized (com.tencent.mm.plugin.appbrand.jsapi.bluetooth.b.class) {
            m2.j("MicroMsg.Ble.BleManager", "open appId:%s", str);
            if (m41.b.c()) {
                Map map2 = com.tencent.mm.plugin.appbrand.jsapi.bluetooth.b.f75542a;
                if (((HashMap) map2).containsKey(str)) {
                    m2.j("MicroMsg.Ble.BleManager", "already open appId:%s", str);
                } else {
                    com.tencent.mm.plugin.appbrand.jsapi.bluetooth.e eVar = new com.tencent.mm.plugin.appbrand.jsapi.bluetooth.e(str);
                    synchronized (eVar) {
                        g41.c cVar = new g41.c(a3.f181960a);
                        eVar.f75554f = cVar;
                        cVar.a();
                        eVar.f75554f.f236002a.f258899c = new com.tencent.mm.plugin.appbrand.jsapi.bluetooth.c(eVar);
                    }
                    ((CopyOnWriteArrayList) eVar.f75555g).add(uVar);
                    ((CopyOnWriteArrayList) eVar.f75556h).add(vVar);
                    g41.c cVarI = eVar.i();
                    if (cVarI != null) {
                        cVarI.f236002a.f258900d = wVar;
                    }
                    g41.c cVarI2 = eVar.i();
                    if (cVarI2 != null) {
                        cVarI2.f236002a.f258901e = xVar;
                    }
                    ((HashMap) map2).put(str, eVar);
                    x0.a(str, eVar);
                    com.tencent.mm.plugin.appbrand.jsapi.bluetooth.g.f75565a.a(str, eVar);
                    com.tencent.mm.plugin.appbrand.jsapi.bluetooth.b.c();
                }
                if (m41.b.b()) {
                    mVar = k41.m.f286144e;
                } else {
                    m2.e("MicroMsg.Ble.BleManager", "bluetooth not enable, err", null);
                    mVar = k41.m.f286148i;
                }
            } else {
                m2.e("MicroMsg.Ble.BleManager", "api version is below 18", null);
                mVar = k41.m.f286154o;
            }
        }
        k41.m mVarE = E(lVar, mVar);
        HashMap map3 = new HashMap();
        int i17 = mVarE.f286164a;
        if (i17 == 0) {
            if (jSONObject != null) {
                m2.j("MicroMsg.JsApiOpenBluetoothAdapter", "doSomeGlobalConfigAfterOpenBluetoothAdapter, data: " + jSONObject, null);
                if (jSONObject.has("refreshCache")) {
                    try {
                        boolean z16 = jSONObject.getBoolean("refreshCache");
                        m2.j("MicroMsg.Ble.BleConfig", "setDefaultRefreshCache, defaultRefreshCache: " + z16, null);
                        g41.b.f235996g = z16;
                    } catch (JSONException unused) {
                    }
                }
            }
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            map3.put("errno", 0);
            lVar.a(i16, t("ok", map3));
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.a(1);
            return;
        }
        if (i17 == 10001) {
            map3.put("errCode", 10001);
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            map3.put("errno", 1500102);
            lVar.a(i16, t("fail:not available", map3));
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.b(2, 7);
            return;
        }
        if (i17 != 10009) {
            map3.put("errCode", Integer.valueOf(i17));
            lVar.a(i16, p(mVarE.f286165b, mVarE.f286166c, map3));
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.a(2);
        } else {
            map3.put("errCode", 10009);
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            map3.put("errno", 1500105);
            lVar.a(i16, t("fail:system not support", map3));
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.b(2, 8);
        }
    }

    public final void D(h4 h4Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String str;
        String str2;
        int iOrdinal = h4Var.ordinal();
        if (iOrdinal == 0) {
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 4);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            lVar.a(i16, u(str2, jSONObject2));
            return;
        }
        if (iOrdinal == 1) {
            C(lVar, jSONObject, i16, lVar.getAppId());
            return;
        }
        if (iOrdinal != 2) {
            return;
        }
        str = TextUtils.isEmpty(null) ? "fail:system permission denied" : null;
        str2 = str != null ? str : "";
        String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("errno", 3);
        } catch (Exception e17) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
        }
        lVar.a(i16, u(str2, jSONObject3));
    }

    public k41.m E(com.tencent.mm.plugin.appbrand.jsapi.l lVar, k41.m mVar) {
        return mVar;
    }
}
