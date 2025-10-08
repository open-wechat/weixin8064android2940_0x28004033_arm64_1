package e81;

import android.app.Activity;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.l2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import g81.s;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import ue.u;

/* loaded from: classes11.dex */
public class f extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 318;
    public static final String NAME = "getConnectedWifi";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        Context f139119d = lVar.getF139119d();
        if (f139119d == null) {
            m2.e("MicroMsg.JsApiGetConnectedWifi", "mContext is null, invoke fail!", null);
            HashMap map = new HashMap();
            map.put("errCode", 12010);
            String str = z.f182616a;
            map.put("errno", 4);
            lVar.a(i16, t("fail:context is null", map));
            return;
        }
        if (!m.f219747g) {
            m2.e("MicroMsg.JsApiGetConnectedWifi", "not invoke startWifi", null);
            HashMap map2 = new HashMap();
            map2.put("errCode", 12000);
            String str2 = z.f182616a;
            map2.put("errno", 1505001);
            lVar.a(i16, t("fail:not invoke startWifi", map2));
            return;
        }
        f81.l.b(f139119d);
        if (!s.b()) {
            m2.e("MicroMsg.JsApiGetConnectedWifi", "wifi is disable,invoke fail!", null);
            HashMap map3 = new HashMap();
            map3.put("errCode", 12005);
            String str3 = z.f182616a;
            map3.put("errno", 1505002);
            lVar.a(i16, t("fail:wifi is disable", map3));
            return;
        }
        f81.h hVarA = f81.e.f227186a.a(jSONObject != null ? jSONObject.optBoolean("acceptIncompleteWiFiInfo", false) : false);
        if (hVarA == null || !hVarA.a()) {
            if (!qt4.d.d() && !l2.a()) {
                HashMap map4 = new HashMap();
                map4.put("errCode", 12006);
                String str4 = z.f182616a;
                map4.put("errno", 1505003);
                lVar.a(i16, t("fail:may be not open GPS", map4));
                m2.e("MicroMsg.JsApiGetConnectedWifi", "wifiList is empty, may be not open GPS", null);
                return;
            }
            boolean zB = u.b((Activity) f139119d, lVar, "android.permission.ACCESS_FINE_LOCATION");
            m2.j("MicroMsg.JsApiGetConnectedWifi", "checkLocation:%b", Boolean.valueOf(zB));
            if (!zB) {
                HashMap map5 = new HashMap();
                map5.put("errCode", 12012);
                String str5 = z.f182616a;
                map5.put("errno", 1505004);
                lVar.a(i16, t("fail:may be not obtain GPS Perrmission", map5));
                m2.e("MicroMsg.JsApiGetConnectedWifi", "wifiList is empty, may be not obtain GPS Perrmission", null);
                return;
            }
            if (hVarA == null) {
                m2.e("MicroMsg.JsApiGetConnectedWifi", "currentWifi is null", null);
                HashMap map6 = new HashMap();
                map6.put("errCode", 12010);
                String str6 = z.f182616a;
                map6.put("errno", 1505005);
                lVar.a(i16, t("fail:currentWifi is null", map6));
                return;
            }
            m2.e("MicroMsg.JsApiGetConnectedWifi", "currentWifi is invalid", null);
            String str7 = TextUtils.isEmpty(null) ? "fail:current connected wifi is invalid" : null;
            String str8 = str7 != null ? str7 : "";
            String str9 = z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 1505006);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            lVar.a(i16, u(str8, jSONObject2));
            return;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) a3.f181960a.getSystemService("connectivity");
        if (connectivityManager == null) {
            m2.e("MicroMsg.JsApiGetConnectedWifi", "ConnectivityManager is null", null);
            HashMap map7 = new HashMap();
            map7.put("errCode", 12010);
            String str10 = z.f182616a;
            map7.put("errno", 4);
            lVar.a(i16, t("fail:connectivityManager is null", map7));
            return;
        }
        boolean zOptBoolean = jSONObject != null ? jSONObject.optBoolean("checkNetInfo") : false;
        m2.j("MicroMsg.JsApiGetConnectedWifi", "checkNetInfo: " + zOptBoolean, null);
        if (zOptBoolean || f139119d.getApplicationInfo().targetSdkVersion < 29 || Build.VERSION.SDK_INT < 29) {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                m2.e("MicroMsg.JsApiGetConnectedWifi", "netInfo is null", null);
                HashMap map8 = new HashMap();
                map8.put("errCode", 12010);
                String str11 = z.f182616a;
                map8.put("errno", 1505040);
                lVar.a(i16, t("fail:netInfo is null", map8));
                return;
            }
            if (activeNetworkInfo.getDetailedState() != NetworkInfo.DetailedState.CONNECTED) {
                m2.e("MicroMsg.JsApiGetConnectedWifi", "ConnectivityManager is null, detailState:%s", activeNetworkInfo.getDetailedState());
                HashMap map9 = new HashMap();
                map9.put("errCode", 12010);
                String str12 = z.f182616a;
                map9.put("errno", 1505040);
                lVar.a(i16, t("fail:detailState is not connected", map9));
                return;
            }
        }
        m2.j("MicroMsg.JsApiGetConnectedWifi", "[invoke]currentWifi:%s", hVarA);
        try {
            HashMap map10 = new HashMap();
            map10.put("wifi", hVarA.b());
            map10.put("errCode", 0);
            String str13 = z.f182616a;
            map10.put("errno", 0);
            lVar.a(i16, t("ok", map10));
        } catch (JSONException e17) {
            m2.n("MicroMsg.JsApiGetConnectedWifi", e17, "", new Object[0]);
            HashMap map11 = new HashMap();
            map11.put("errCode", 12010);
            String str14 = z.f182616a;
            map11.put("errno", 4);
            lVar.a(i16, t("fail:parse json err", map11));
        }
    }
}
