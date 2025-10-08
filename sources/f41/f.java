package f41;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class f extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 722;
    private static final String NAME = "closeBLEPeripheralServer";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l env, JSONObject jSONObject, int i16) {
        kotlin.jvm.internal.o.g(env, "env");
        if (jSONObject == null || !jSONObject.has("serverId")) {
            m2.e("MicroMsg.BLE.JsApiCloseBlePeripheralServer", "createBLEPeripheralServer data is invalid", null);
            m41.a.a(this, i16, env, 10013, "fail:invalid data", null, 16, null);
            return;
        }
        int iOptInt = jSONObject.optInt("serverId");
        d0 d0Var = d0.f225808a;
        boolean z16 = false;
        if (!d0.f225812e) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) d0.f225809b;
            a0 a0Var = (a0) concurrentHashMap.get(Integer.valueOf(iOptInt));
            if (a0Var != null) {
                a0Var.c();
                if (concurrentHashMap.remove(Integer.valueOf(iOptInt)) != null) {
                    z16 = true;
                }
            }
        }
        if (z16) {
            m41.a.b(this, i16, env, null);
            return;
        }
        m2.j("MicroMsg.BLE.JsApiCloseBlePeripheralServer", "invoke: fail: #" + iOptInt + " server is not exists", null);
        m41.a.a(this, i16, env, 10020, "fail: no server", null, 16, null);
    }
}
