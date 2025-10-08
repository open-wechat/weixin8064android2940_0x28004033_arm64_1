package e41;

import android.text.TextUtils;
import com.tencent.mapsdk.internal.cm;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class j extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 182;
    private static final String NAME = "getBLEDeviceServices";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.a(136);
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiGetBLEDeviceServices", "getBLEDeviceServices data is null", null);
            String str = TextUtils.isEmpty("fail:invalid data") ? "fail:jsapi invalid request data" : "fail:invalid data";
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 101);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            lVar.a(i16, u(str, jSONObject2));
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.b(138, 139);
            return;
        }
        String appId = lVar.getAppId();
        m2.j("MicroMsg.JsApiGetBLEDeviceServices", "appId:%s getBLEDeviceServices data %s", appId, jSONObject.toString());
        com.tencent.mm.plugin.appbrand.jsapi.bluetooth.e eVarB = com.tencent.mm.plugin.appbrand.jsapi.bluetooth.b.b(lVar.getAppId());
        if (eVarB == null) {
            m2.e("MicroMsg.JsApiGetBLEDeviceServices", "bleWorker is null, may not open ble", null);
            HashMap map = new HashMap();
            map.put("errCode", 10000);
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            map.put("errno", 1500101);
            lVar.a(i16, t("fail:not init", map));
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.b(138, 141);
            return;
        }
        if (m41.b.b()) {
            String strOptString = jSONObject.optString("deviceId");
            boolean zOptBoolean = jSONObject.optBoolean("doDiscover", false);
            m2.j("MicroMsg.JsApiGetBLEDeviceServices", "deviceId: %s, doDiscover: %b", strOptString, Boolean.valueOf(zOptBoolean));
            if (zOptBoolean) {
                eVarB.h(strOptString, new i41.e(strOptString), new i(this, appId, eVarB, strOptString, lVar, i16));
                return;
            } else {
                C(lVar, i16, eVarB.j(strOptString, true));
                return;
            }
        }
        m2.e("MicroMsg.JsApiGetBLEDeviceServices", "adapter is null or not enabled!", null);
        HashMap map2 = new HashMap();
        map2.put("errCode", 10001);
        String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
        map2.put("errno", 1500102);
        lVar.a(i16, t("fail:not available", map2));
        com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.b(138, 145);
    }

    public final void C(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, List list) {
        HashMap map = new HashMap();
        if (list == null || list.size() <= 0) {
            m2.e("MicroMsg.JsApiGetBLEDeviceServices", "not found services", null);
            map.put("errCode", Integer.valueOf(CodecError.CONFIG_SURFACE_NOT_VALID));
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            map.put("errno", 1500103);
            lVar.a(i16, t("fail:no service", map));
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.b(138, 144);
            return;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            k41.g gVar = (k41.g) it.next();
            if (x8.K0(gVar.f286141a)) {
                m2.e("MicroMsg.JsApiGetBLEDeviceServices", "get uuid is null", null);
            } else {
                try {
                    if (gVar.f286143c == null) {
                        JSONObject jSONObject = new JSONObject();
                        gVar.f286143c = jSONObject;
                        jSONObject.put("uuid", gVar.f286141a);
                        gVar.f286143c.put("isPrimary", gVar.f286142b);
                    }
                    jSONArray.put(gVar.f286143c);
                } catch (JSONException e16) {
                    m2.e("MicroMsg.JsApiGetBLEDeviceServices", "JSONException %s", e16.getMessage());
                }
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put(cm.a_, jSONArray);
            jSONObject2.put("errCode", 0);
        } catch (JSONException e17) {
            m2.n("MicroMsg.JsApiGetBLEDeviceServices", e17, "", new Object[0]);
        }
        m2.j("MicroMsg.JsApiGetBLEDeviceServices", "retJson %s", jSONObject2.toString());
        String str2 = TextUtils.isEmpty(null) ? "ok" : null;
        String str3 = str2 != null ? str2 : "";
        String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
        try {
            jSONObject2.put("errno", 0);
        } catch (Exception e18) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
        }
        lVar.a(i16, u(str3, jSONObject2));
        com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.a(137);
    }
}
