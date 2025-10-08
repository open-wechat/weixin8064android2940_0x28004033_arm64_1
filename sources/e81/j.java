package e81;

import android.content.Context;
import android.os.Looper;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.l2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import g81.s;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ue.u;

/* loaded from: classes11.dex */
public class j extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 317;
    public static final String NAME = "getWifiList";

    public static void C(j jVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, Context context, f81.i iVar) {
        jVar.getClass();
        if (!iVar.f227192a.equals("ok")) {
            m2.e("MicroMsg.JsApiGetWifiList", "error, mErrorMsg:%s", iVar.f227192a);
            HashMap map = new HashMap();
            map.put("errCode", 12010);
            String str = "fail:" + iVar.f227192a;
            if (str == null) {
                str = "fail:internal error";
            }
            String str2 = z.f182616a;
            map.put("errno", 4);
            lVar.a(i16, jVar.t(str, map));
            return;
        }
        try {
            m2.j("MicroMsg.JsApiGetWifiList", "onGetWifiList size:%d", Integer.valueOf(((ArrayList) iVar.f227193b).size()));
            if (((ArrayList) iVar.f227193b).size() == 0) {
                if (!l2.a()) {
                    HashMap map2 = new HashMap();
                    map2.put("errCode", 12006);
                    String str3 = z.f182616a;
                    map2.put("errno", 1505003);
                    lVar.a(i16, jVar.t("fail:may be not open GPS", map2));
                    m2.e("MicroMsg.JsApiGetWifiList", "wifiList is empty, may be not open GPS", null);
                    return;
                }
                boolean zB = u.b(context, lVar, "android.permission.ACCESS_FINE_LOCATION");
                m2.j("MicroMsg.JsApiGetWifiList", "checkLocation:%b", Boolean.valueOf(zB));
                if (!zB) {
                    HashMap map3 = new HashMap();
                    map3.put("errCode", 12012);
                    String str4 = z.f182616a;
                    map3.put("errno", 1505004);
                    lVar.a(i16, jVar.t("fail:may be not obtain GPS Perrmission", map3));
                    m2.e("MicroMsg.JsApiGetWifiList", "wifiList is empty, may be not obtain GPS Perrmission", null);
                    return;
                }
            }
            HashMap map4 = new HashMap();
            map4.put("errCode", 0);
            String str5 = z.f182616a;
            map4.put("errno", 0);
            lVar.a(i16, jVar.t("ok", map4));
            i iVar2 = new i();
            HashMap map5 = new HashMap();
            JSONArray jSONArray = new JSONArray();
            Iterator it = ((ArrayList) iVar.f227193b).iterator();
            while (it.hasNext()) {
                jSONArray.put(((f81.h) it.next()).b());
            }
            map5.put("wifiList", jSONArray);
            iVar2.p(lVar);
            iVar2.f76781h = 0;
            iVar2.t(map5);
            iVar2.m();
        } catch (JSONException e16) {
            m2.n("MicroMsg.JsApiGetWifiList", e16, "", new Object[0]);
            HashMap map6 = new HashMap();
            map6.put("errCode", 12010);
            String str6 = z.f182616a;
            map6.put("errno", 4);
            lVar.a(i16, jVar.t("fail:parse json err", map6));
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        Context f139119d = lVar.getF139119d();
        if (f139119d == null) {
            m2.e("MicroMsg.JsApiGetWifiList", "mContext is null, invoke fail!", null);
            HashMap map = new HashMap();
            map.put("errCode", 12010);
            String str = z.f182616a;
            map.put("errno", 4);
            lVar.a(i16, t("fail:context is null", map));
            return;
        }
        if (!m.f219747g) {
            m2.e("MicroMsg.JsApiGetWifiList", "not invoke startWifi", null);
            HashMap map2 = new HashMap();
            map2.put("errCode", 12000);
            String str2 = z.f182616a;
            map2.put("errno", 1505001);
            lVar.a(i16, t("fail:not invoke startWifi", map2));
            return;
        }
        f81.l.b(f139119d);
        if (!s.b()) {
            m2.e("MicroMsg.JsApiGetWifiList", "wifi is disable,invoke fail!", null);
            HashMap map3 = new HashMap();
            map3.put("errCode", 12005);
            String str3 = z.f182616a;
            map3.put("errno", 1505002);
            lVar.a(i16, t("fail:wifi is disable", map3));
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        e4 e4Var = new e4(Looper.getMainLooper(), (d4) new g(this, atomicBoolean, lVar, i16, f139119d), false);
        h hVar = new h(this, e4Var, atomicBoolean, lVar, i16, f139119d);
        m2.j("MicroMsg.WiFiManagerWrapper", "getWifiListAsync", null);
        f81.l.f227196c = null;
        if (f81.l.f227194a && s.b()) {
            m2.j("MicroMsg.WiFiManagerWrapper", "getWifiListAsync, startScan", null);
            s.d();
            f81.l.f227200g = hVar;
        } else {
            f81.i iVar = new f81.i();
            if (f81.l.f227194a) {
                iVar.f227192a = "wifi is disable";
            } else {
                iVar.f227192a = "sdk not init";
            }
            hVar.a(iVar);
        }
        long jOptLong = jSONObject != null ? jSONObject.optLong("timeout", 10000L) : 10000L;
        m2.j("MicroMsg.JsApiGetWifiList", "invoke, getWifiListAsyncTimeoutMills: " + jOptLong, null);
        e4Var.c(jOptLong, jOptLong);
    }
}
