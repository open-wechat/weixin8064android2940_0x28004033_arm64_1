package e41;

import android.util.Base64;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Arrays;
import java.util.Map;
import org.json.JSONObject;
import ph5.c1;

/* loaded from: classes8.dex */
public final class p extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 815;
    public static final String NAME = "makeBluetoothPair";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        byte[] bArrDecode;
        String string;
        if (lVar == null) {
            m2.s("MicroMsg.AppBrand.JsApiMakeBluetoothPair", "env is null", new Object[0]);
            return;
        }
        if (jSONObject == null || !jSONObject.has("deviceId")) {
            m2.s("MicroMsg.AppBrand.JsApiMakeBluetoothPair", "data is null or do not have key: deviceId", new Object[0]);
            Map mapK = c1.k(new oh5.l("errCode", 10013));
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            mapK.put("errno", 101);
            lVar.a(i16, t("fail:invalid data", mapK));
            return;
        }
        String appId = lVar.getAppId();
        m2.j("MicroMsg.AppBrand.JsApiMakeBluetoothPair", "appId: " + appId + ", data: " + jSONObject, new Object[0]);
        com.tencent.mm.plugin.appbrand.jsapi.bluetooth.e eVarB = com.tencent.mm.plugin.appbrand.jsapi.bluetooth.b.b(appId);
        if (eVarB == null) {
            m2.s("MicroMsg.AppBrand.JsApiMakeBluetoothPair", "bleWorker is null", new Object[0]);
            Map mapK2 = c1.k(new oh5.l("errCode", 10000));
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            mapK2.put("errno", 1500101);
            lVar.a(i16, t("fail:not init", mapK2));
            return;
        }
        String strOptString = jSONObject.optString("deviceId", null);
        if (strOptString == null) {
            m2.s("MicroMsg.AppBrand.JsApiMakeBluetoothPair", "deviceId is null", new Object[0]);
            Map mapK3 = c1.k(new oh5.l("errCode", 10013));
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            mapK3.put("errno", 101);
            lVar.a(i16, t("fail:invalid data", mapK3));
            return;
        }
        String strOptString2 = jSONObject.optString("pin", null);
        if (strOptString2 == null) {
            bArrDecode = null;
        } else {
            try {
                bArrDecode = Base64.decode(strOptString2, 2);
            } catch (Exception e16) {
                m2.s("MicroMsg.AppBrand.JsApiMakeBluetoothPair", "decode pin fail since " + e16, new Object[0]);
                Map mapK4 = c1.k(new oh5.l("errCode", 10013));
                String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                mapK4.put("errno", 101);
                lVar.a(i16, t("fail:invalid data", mapK4));
                return;
            }
        }
        long jOptLong = jSONObject.optLong("timeout", 20000L);
        boolean zOptBoolean = jSONObject.optBoolean("forcePair", false);
        boolean zOptBoolean2 = jSONObject.optBoolean("useOldImpl", false);
        StringBuilder sb6 = new StringBuilder("deviceId: ");
        sb6.append(strOptString);
        sb6.append(", pin: ");
        if (bArrDecode != null) {
            string = Arrays.toString(bArrDecode);
            kotlin.jvm.internal.o.f(string, "toString(...)");
        } else {
            string = null;
        }
        sb6.append(string);
        sb6.append(", timeoutMs: ");
        sb6.append(jOptLong);
        sb6.append(", forcePair: ");
        sb6.append(zOptBoolean);
        sb6.append(", useOldImpl: ");
        sb6.append(zOptBoolean2);
        m2.j("MicroMsg.AppBrand.JsApiMakeBluetoothPair", sb6.toString(), new Object[0]);
        eVarB.h(strOptString, new i41.j(strOptString, bArrDecode, jOptLong, zOptBoolean, zOptBoolean2), new o(appId, this, i16, lVar));
    }
}
