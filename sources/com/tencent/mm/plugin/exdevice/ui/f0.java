package com.tencent.mm.plugin.exdevice.ui;

import android.util.Base64;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class f0 implements com.tencent.mm.plugin.exdevice.model.b2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ExdeviceBindDeviceUI f93906a;

    public f0(ExdeviceBindDeviceUI exdeviceBindDeviceUI) {
        this.f93906a = exdeviceBindDeviceUI;
    }

    @Override // com.tencent.mm.plugin.exdevice.model.b2
    public void a(int i16, Object... objArr) throws JSONException {
        String string;
        String string2;
        JSONObject jSONObject;
        if (i16 != 10 || objArr == null) {
            return;
        }
        try {
            jSONObject = new JSONObject(new String((byte[]) objArr[0]));
            JSONObject jSONObject2 = jSONObject.getJSONObject("deviceInfo");
            string2 = jSONObject2.getString("deviceType");
            try {
                string = jSONObject2.getString("deviceId");
                try {
                } catch (Exception e16) {
                    e = e16;
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ExdeviceBindDeviceUI", e, "", new Object[0]);
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ExdeviceBindDeviceUI", "json decode failed: deviceInfo decode", null);
                    if (string2 != null) {
                        return;
                    } else {
                        return;
                    }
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
        String string3 = !jSONObject.isNull("manufacturerData") ? jSONObject.getString("manufacturerData") : null;
        if (string2 != null || string == null) {
            return;
        }
        ExdeviceBindDeviceUI exdeviceBindDeviceUI = this.f93906a;
        t0 t0Var = new t0(exdeviceBindDeviceUI, null);
        t0Var.f94120b = p0.CONNECT_PROTO_TYPE_WIFI;
        r0 r0Var = new r0(exdeviceBindDeviceUI, null);
        t0Var.f94122d = r0Var;
        r0Var.f94091a = string2;
        r0Var.f94092b = string;
        if (x8.K0(string3)) {
            t0Var.f94127i = null;
        } else {
            String strEncodeToString = Base64.encodeToString(string3.getBytes(), 2);
            t0Var.f94127i = strEncodeToString;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdeviceBindDeviceUI", "device.mManufacturerData: %s", strEncodeToString);
        }
        com.tencent.mm.sdk.platformtools.x3.h(new e0(this, t0Var));
    }
}
