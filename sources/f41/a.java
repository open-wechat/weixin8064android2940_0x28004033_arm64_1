package f41;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class a {
    public static final void a(com.tencent.mm.plugin.appbrand.jsapi.l component, String deviceID, String serverID, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(component, "component");
        kotlin.jvm.internal.o.g(deviceID, "deviceID");
        kotlin.jvm.internal.o.g(serverID, "serverID");
        m2.j("MicroMsg.BLE.BlePeripheralPublishEventFuns", "jOnBLEPeripheralConnectionStateChanged: connected = " + z16 + ", deviceID = " + deviceID + ", serverID = " + serverID, null);
        try {
            u uVar = new u();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("deviceId", deviceID);
            jSONObject.put("serverId", serverID);
            jSONObject.put("connected", z16);
            uVar.r(jSONObject.toString());
            uVar.p(component);
            uVar.m();
        } catch (JSONException e16) {
            m2.e("MicroMsg.BLE.BlePeripheralPublishEventFuns", "BlePeripheralPublishEventFuns fail", e16);
        }
    }
}
