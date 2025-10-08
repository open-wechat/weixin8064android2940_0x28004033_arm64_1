package f41;

import android.bluetooth.BluetoothGattService;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.UUID;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class j extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 724;
    private static final String NAME = "removeBLEPeripheralService";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l env, JSONObject jSONObject, int i16) {
        kotlin.jvm.internal.o.g(env, "env");
        if (!m41.b.b()) {
            m41.a.a(this, i16, env, 10001, "fail:not available", null, 16, null);
            m2.j("MicroMsg.BLE.JsApiRemoveBlePeripheralService", "invoke: Ble is not available", null);
            return;
        }
        if (jSONObject == null || !jSONObject.has("serverId") || !jSONObject.has("serviceId")) {
            m2.e("MicroMsg.BLE.JsApiRemoveBlePeripheralService", "invoke data is invalid", null);
            m41.a.a(this, i16, env, 10013, "fail:invalid data", null, 16, null);
            return;
        }
        a0 a0VarB = d0.f225808a.b(jSONObject.optInt("serverId"));
        if (a0VarB == null) {
            m2.j("MicroMsg.BLE.JsApiRemoveBlePeripheralService", "invoke: retrieve a null server", null);
            m41.a.a(this, i16, env, 10020, "fail: no server", null, 16, null);
            return;
        }
        try {
            UUID uuidA = n41.a.a(jSONObject.optString("serviceId"));
            kotlin.jvm.internal.o.f(uuidA, "fromString(...)");
            BluetoothGattService service = a0VarB.a().getService(uuidA);
            if (service == null) {
                m41.a.a(this, i16, env, CodecError.CONFIG_SURFACE_NOT_VALID, "fail:no service", null, 16, null);
                return;
            }
            if (!m41.a.d("android.permission.BLUETOOTH_CONNECT")) {
                m41.a.a(this, i16, env, 3, "fail:system permission denied", null, 16, null);
                return;
            }
            try {
                if (a0VarB.a().removeService(service)) {
                    m41.a.b(this, i16, env, null);
                } else {
                    m41.a.a(this, i16, env, 10008, "fail: remove #" + uuidA + " service fail", null, 16, null);
                }
            } catch (SecurityException unused) {
                m41.a.a(this, i16, env, 3, "fail:system permission denied", null, 16, null);
            }
        } catch (Exception unused2) {
            m41.a.a(this, i16, env, 10013, "fail:invalid data", null, 16, null);
        }
    }
}
