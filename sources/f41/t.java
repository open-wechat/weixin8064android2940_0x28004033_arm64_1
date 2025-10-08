package f41;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class t extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 727;
    private static final String NAME = "writeBLEPeripheralCharacteristicValue";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l env, JSONObject jSONObject, int i16) {
        kotlin.jvm.internal.o.g(env, "env");
        if (!m41.b.b()) {
            m41.a.a(this, i16, env, 10001, "fail:not available", null, 16, null);
            m2.j("MicroMsg.BLE.JsApiWriteBlePeripheralCharacteristicValue", "invoke: Ble is not available", null);
            return;
        }
        if (jSONObject == null || !jSONObject.has("serverId")) {
            m41.a.a(this, i16, env, 10013, "fail:invalid data", null, 16, null);
            return;
        }
        a0 a0VarB = d0.f225808a.b(jSONObject.optInt("serverId"));
        if (a0VarB == null) {
            m41.a.a(this, i16, env, 10020, "fail: no server", null, 16, null);
            return;
        }
        if (a0VarB.f225791a != e0.f225815f) {
            m41.a.a(this, i16, env, 10000, "fail:not init", null, 16, null);
            return;
        }
        try {
            String strOptString = jSONObject.optString("serviceId", "");
            String strOptString2 = jSONObject.optString("characteristicId", "");
            boolean zOptBoolean = jSONObject.optBoolean("needNotify", false);
            int iOptInt = jSONObject.optInt("callbackId", -1);
            String strOptString3 = jSONObject.optString("value");
            m2.j("MicroMsg.BLE.JsApiWriteBlePeripheralCharacteristicValue", "invoke: write = " + strOptString3 + " serviceId = %s, characteristicId = %s, needNotify = %s, jCallbackId = %s", strOptString, strOptString2, String.valueOf(zOptBoolean), String.valueOf(iOptInt));
            UUID uuidA = n41.a.a(strOptString);
            kotlin.jvm.internal.o.f(uuidA, "fromString(...)");
            UUID uuidA2 = n41.a.a(strOptString2);
            kotlin.jvm.internal.o.f(uuidA2, "fromString(...)");
            kotlin.jvm.internal.o.d(strOptString3);
            a0VarB.b(uuidA, uuidA2, zOptBoolean, iOptInt, strOptString3);
            m41.a.b(this, i16, env, null);
        } catch (IllegalArgumentException e16) {
            m2.e("MicroMsg.BLE.JsApiWriteBlePeripheralCharacteristicValue", "invoke: fail: " + e16, null);
            m41.a.a(this, i16, env, 10013, "fail:invalid data", null, 16, null);
        } catch (JSONException e17) {
            m2.e("MicroMsg.BLE.JsApiWriteBlePeripheralCharacteristicValue", "invoke: fail: " + e17, null);
            m41.a.a(this, i16, env, 10013, "fail:invalid data", null, 16, null);
        }
    }
}
