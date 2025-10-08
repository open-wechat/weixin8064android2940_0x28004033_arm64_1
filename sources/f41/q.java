package f41;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;
import rd5.t0;

/* loaded from: classes8.dex */
public final class q extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 725;
    private static final String NAME = "startBLEPeripheralAdvertising";

    /* renamed from: g, reason: collision with root package name */
    public static final n f225845g = new n(null);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l env, JSONObject jSONObject, int i16) {
        kotlin.jvm.internal.o.g(env, "env");
        if (!m41.b.b()) {
            m41.a.a(this, i16, env, 10001, "fail:not available", null, 16, null);
            m2.j("MicroMsg.BLE.JsApiStartBlePeripheralAdvertising", "invoke: Ble is not available", null);
        } else {
            ((t0) t0.f344539d).h(new o(this, jSONObject, i16, env), "MicroMsg.BLE.Peripheral");
        }
    }
}
