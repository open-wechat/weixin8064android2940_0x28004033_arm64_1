package com.tencent.mm.plugin.exdevice.model;

import com.tencent.mm.autogen.events.ExDeviceLanDeviceScanResultEvent;
import com.tencent.mm.sdk.platformtools.x8;
import dl.j6;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class f1 implements b2 {

    /* renamed from: a */
    public final /* synthetic */ j1 f93341a;

    public f1(j1 j1Var) {
        this.f93341a = j1Var;
    }

    @Override // com.tencent.mm.plugin.exdevice.model.b2
    public void a(int i16, Object... objArr) throws JSONException {
        Exception e16;
        JSONObject jSONObject;
        String string;
        String string2;
        if (i16 != 14 || objArr == null || objArr.length < 1) {
            return;
        }
        Object obj = objArr[0];
        if (obj instanceof byte[]) {
            try {
                jSONObject = new JSONObject(new String((byte[]) obj)).getJSONObject("deviceInfo");
                try {
                    string = jSONObject.getString("deviceType");
                    try {
                        string2 = jSONObject.getString("deviceId");
                    } catch (Exception e17) {
                        e16 = e17;
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceWCLanSDKUtil", "JSON decode failed in get device profile callback %s", e16);
                        string2 = null;
                        if (string != null) {
                        }
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceWCLanSDKUtil", "deviceType or deviceId is null in mWCLanGetDeviceProfileCallbackReceiver! ", null);
                        return;
                    }
                } catch (Exception e18) {
                    e16 = e18;
                    string = null;
                }
            } catch (Exception e19) {
                e16 = e19;
                jSONObject = null;
                string = null;
            }
            if (string != null || string2 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceWCLanSDKUtil", "deviceType or deviceId is null in mWCLanGetDeviceProfileCallbackReceiver! ", null);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceWCLanSDKUtil", "get device deviceType =" + string + ",deviceId = " + string2, null);
            if (l3.ya().d1(string2) == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceWCLanSDKUtil", "hdInfo null, %s", string2);
                return;
            }
            j1 j1Var = this.f93341a;
            j1Var.f93388e.put(string2, jSONObject.toString().getBytes());
            ExDeviceLanDeviceScanResultEvent exDeviceLanDeviceScanResultEvent = new ExDeviceLanDeviceScanResultEvent();
            j6 j6Var = exDeviceLanDeviceScanResultEvent.f51495g;
            j6Var.f213261a = string2;
            HashMap map = j1Var.f93390g;
            if (map.containsKey(string2)) {
                String str = (String) map.get(string2);
                if (!x8.K0(str)) {
                    j6Var.f213262b = str.getBytes();
                }
                map.remove(string2);
            }
            exDeviceLanDeviceScanResultEvent.e();
        }
    }
}
