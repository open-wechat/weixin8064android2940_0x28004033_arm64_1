package f41;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;
import rd5.t0;

/* loaded from: classes8.dex */
public final class s extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 726;
    private static final String NAME = "stopBLEPeripheralAdvertising";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l env, JSONObject jSONObject, int i16) {
        kotlin.jvm.internal.o.g(env, "env");
        if (jSONObject == null || !jSONObject.has("serverId")) {
            m2.e("MicroMsg.BLE.JsApiStopBlePeripheralAdvertising", "createBLEPeripheralServer data is invalid", null);
            m41.a.a(this, i16, env, 10013, "fail:invalid data", null, 16, null);
        } else {
            ((t0) t0.f344539d).h(new r(jSONObject, this, i16, env), "MicroMsg.BLE.Peripheral");
        }
    }
}
