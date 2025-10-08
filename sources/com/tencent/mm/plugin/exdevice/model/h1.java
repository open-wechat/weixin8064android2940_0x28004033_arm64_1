package com.tencent.mm.plugin.exdevice.model;

import com.tencent.mm.autogen.events.ExDeviceLanDeviceRecvDataEvent;
import dl.i6;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class h1 implements b2 {
    public h1(j1 j1Var) {
    }

    @Override // com.tencent.mm.plugin.exdevice.model.b2
    public void a(int i16, Object... objArr) throws JSONException {
        String string;
        String string2;
        if (i16 != 16 || objArr == null || objArr.length < 2) {
            return;
        }
        Object obj = objArr[0];
        if (obj instanceof String) {
            Object obj2 = objArr[1];
            if (obj2 instanceof byte[]) {
                byte[] bArr = (byte[]) obj2;
                try {
                    JSONObject jSONObject = new JSONObject(new String((String) obj));
                    string = jSONObject.getString("deviceType");
                    try {
                        string2 = jSONObject.getString("deviceId");
                    } catch (Exception e16) {
                        e = e16;
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.exdevice.ExdeviceWCLanSDKUtil", e, "", new Object[0]);
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceWCLanSDKUtil", "JSON decode failed in receive notify callback", null);
                        string2 = null;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceWCLanSDKUtil", "receive data = ".concat(new String(bArr)), null);
                        ExDeviceLanDeviceRecvDataEvent exDeviceLanDeviceRecvDataEvent = new ExDeviceLanDeviceRecvDataEvent();
                        i6 i6Var = exDeviceLanDeviceRecvDataEvent.f51494g;
                        i6Var.f213131b = string2;
                        i6Var.f213132c = bArr;
                        i6Var.f213130a = string;
                        exDeviceLanDeviceRecvDataEvent.e();
                    }
                } catch (Exception e17) {
                    e = e17;
                    string = null;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceWCLanSDKUtil", "receive data = ".concat(new String(bArr)), null);
                ExDeviceLanDeviceRecvDataEvent exDeviceLanDeviceRecvDataEvent2 = new ExDeviceLanDeviceRecvDataEvent();
                i6 i6Var2 = exDeviceLanDeviceRecvDataEvent2.f51494g;
                i6Var2.f213131b = string2;
                i6Var2.f213132c = bArr;
                i6Var2.f213130a = string;
                exDeviceLanDeviceRecvDataEvent2.e();
            }
        }
    }
}
