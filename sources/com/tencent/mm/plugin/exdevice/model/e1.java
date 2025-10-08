package com.tencent.mm.plugin.exdevice.model;

import com.tencent.mm.autogen.events.ExDeviceLanDeviceScanResultEvent;
import com.tencent.mm.sdk.platformtools.x8;
import dl.j6;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class e1 implements b2 {

    /* renamed from: a */
    public final /* synthetic */ j1 f93336a;

    public e1(j1 j1Var) {
        this.f93336a = j1Var;
    }

    @Override // com.tencent.mm.plugin.exdevice.model.b2
    public void a(int i16, Object... objArr) throws JSONException {
        String string;
        String string2;
        if (i16 != 10 || objArr == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String((byte[]) objArr[0]));
            JSONObject jSONObject2 = jSONObject.getJSONObject("deviceInfo");
            string2 = jSONObject2.getString("deviceType");
            try {
                string = jSONObject2.getString("deviceId");
                try {
                    boolean zIsNull = jSONObject.isNull("manufacturerData");
                    j1 j1Var = this.f93336a;
                    if (!zIsNull) {
                        j1Var.f93390g.put(string, jSONObject.getString("manufacturerData"));
                    }
                    ExDeviceLanDeviceScanResultEvent exDeviceLanDeviceScanResultEvent = new ExDeviceLanDeviceScanResultEvent();
                    j6 j6Var = exDeviceLanDeviceScanResultEvent.f51495g;
                    j6Var.f213261a = string;
                    if (j1Var.f93390g.containsKey(string)) {
                        HashMap map = j1Var.f93390g;
                        String str = (String) map.get(string);
                        if (!x8.K0(str)) {
                            j6Var.f213262b = str.getBytes();
                        }
                        map.remove(string);
                    }
                    exDeviceLanDeviceScanResultEvent.e();
                } catch (Exception e16) {
                    e = e16;
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.exdevice.ExdeviceWCLanSDKUtil", e, "", new Object[0]);
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceWCLanSDKUtil", "json decode failed in disc package callback!", null);
                    if (string2 != null) {
                    }
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceWCLanSDKUtil", "deviceType or deviceId is null in mWCLanDeviceDiscPackageCallbackReceiver! ", null);
                }
            } catch (Exception e17) {
                e = e17;
                string = null;
            }
        } catch (Exception e18) {
            e = e18;
            string = null;
            string2 = null;
        }
        if (string2 != null || string == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceWCLanSDKUtil", "deviceType or deviceId is null in mWCLanDeviceDiscPackageCallbackReceiver! ", null);
        }
    }
}
