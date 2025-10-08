package com.tencent.mm.plugin.exdevice.model;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class w0 implements b2 {

    /* renamed from: a */
    public final /* synthetic */ z0 f93538a;

    public w0(z0 z0Var) {
        this.f93538a = z0Var;
    }

    @Override // com.tencent.mm.plugin.exdevice.model.b2
    public void a(int i16, Object... objArr) throws JSONException {
        String string;
        z0 z0Var;
        if (i16 != 13 || objArr == null || objArr.length < 2) {
            return;
        }
        Object obj = objArr[0];
        if (obj instanceof String) {
            Object obj2 = objArr[1];
            if (obj2 instanceof Integer) {
                String str = (String) obj;
                int iIntValue = ((Integer) obj2).intValue();
                try {
                    JSONObject jSONObject = new JSONObject(new String(str));
                    string = jSONObject.getString("deviceId");
                    try {
                        jSONObject.getString("deviceType");
                    } catch (Exception e16) {
                        e = e16;
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.exdevice.ExdeviceSendDataToNetworkDevice", e, "", new Object[0]);
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceSendDataToNetworkDevice", "JSON decode failed in device ConnState notify callback", null);
                        z0Var = this.f93538a;
                        if (iIntValue != -2) {
                        }
                        z0Var.B.put(string, Boolean.FALSE);
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceSendDataToNetworkDevice", "device not connect stateCode = " + iIntValue, null);
                        return;
                    }
                } catch (Exception e17) {
                    e = e17;
                    string = null;
                }
                z0Var = this.f93538a;
                if (iIntValue != -2 || iIntValue == -1 || iIntValue == 0) {
                    z0Var.B.put(string, Boolean.FALSE);
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceSendDataToNetworkDevice", "device not connect stateCode = " + iIntValue, null);
                    return;
                }
                if (iIntValue != 1) {
                    return;
                }
                z0Var.B.put(string, Boolean.TRUE);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceSendDataToNetworkDevice", "device connect", null);
            }
        }
    }
}
