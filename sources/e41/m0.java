package e41;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class m0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 184;
    private static final String NAME = "writeBLECharacteristicValue";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        int i17;
        int i18;
        com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.a(56);
        Integer numValueOf = null;
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiWriteBLECharacteristicValue", "JsApiWriteBLECharacteristicValue data is null", null);
            String str = TextUtils.isEmpty("fail:invalid data") ? "fail:jsapi invalid request data" : "fail:invalid data";
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 101);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            lVar.a(i16, u(str, jSONObject2));
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.b(58, 59);
            return;
        }
        m2.j("MicroMsg.JsApiWriteBLECharacteristicValue", "appId:%s writeBLECharacteristicValue data %s", lVar.getAppId(), jSONObject.toString());
        com.tencent.mm.plugin.appbrand.jsapi.bluetooth.e eVarB = com.tencent.mm.plugin.appbrand.jsapi.bluetooth.b.b(lVar.getAppId());
        if (eVarB == null) {
            m2.e("MicroMsg.JsApiWriteBLECharacteristicValue", "bleWorker is null, may not open ble", null);
            HashMap map = new HashMap();
            map.put("errCode", 10000);
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            map.put("errno", 1500101);
            lVar.a(i16, t("fail:not init", map));
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.b(58, 61);
            return;
        }
        if (!m41.b.b()) {
            m2.e("MicroMsg.JsApiWriteBLECharacteristicValue", "adapter is null or not enabled!", null);
            HashMap map2 = new HashMap();
            map2.put("errCode", 10001);
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            map2.put("errno", 1500102);
            lVar.a(i16, t("fail:not available", map2));
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.b(58, 63);
            return;
        }
        String strOptString = jSONObject.optString("deviceId");
        String strOptString2 = jSONObject.optString("serviceId");
        String strOptString3 = jSONObject.optString("characteristicId");
        if (jSONObject.has("handle")) {
            try {
                numValueOf = Integer.valueOf(jSONObject.getInt("handle"));
            } catch (Exception unused) {
            }
        }
        Integer num = numValueOf;
        String strOptString4 = jSONObject.optString("value");
        boolean zOptBoolean = jSONObject.optBoolean("debug", false);
        boolean zOptBoolean2 = jSONObject.optBoolean("mainThread", false);
        String strOptString5 = jSONObject.optString("writeType");
        if (TextUtils.isEmpty(strOptString5)) {
            i18 = 0;
        } else {
            strOptString5.getClass();
            if (!strOptString5.equals("write")) {
                i17 = strOptString5.equals("writeNoResponse") ? 2 : 1;
                i18 = 0;
            }
            i18 = i17;
        }
        i41.m mVar = new i41.m(strOptString2, strOptString3, num, i18, strOptString4);
        mVar.f286117f = zOptBoolean;
        mVar.f286118g = zOptBoolean2;
        eVarB.h(strOptString, mVar, new l0(this, lVar, i16));
    }
}
