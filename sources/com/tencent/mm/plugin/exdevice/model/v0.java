package com.tencent.mm.plugin.exdevice.model;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class v0 implements b2 {

    /* renamed from: a */
    public final /* synthetic */ z0 f93531a;

    public v0(z0 z0Var) {
        this.f93531a = z0Var;
    }

    @Override // com.tencent.mm.plugin.exdevice.model.b2
    public void a(int i16, Object... objArr) {
        String str;
        if (i16 != 12 || objArr == null || objArr.length < 2) {
            return;
        }
        Object obj = objArr[0];
        if ((obj instanceof Integer) && (objArr[1] instanceof byte[])) {
            int iIntValue = ((Integer) obj).intValue();
            byte[] bArr = (byte[]) objArr[1];
            if (iIntValue <= 0 || (str = (String) this.f93531a.P.get(Integer.valueOf(iIntValue))) == null) {
                return;
            }
            try {
                String str2 = new String(bArr);
                JSONObject jSONObject = new JSONObject(str2);
                if (jSONObject.isNull("errcode") || jSONObject.getInt("errcode") == 0) {
                    p.l(str, "send_data_sucess");
                } else {
                    p.l(str, "send_data_failed");
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceSendDataToNetworkDevice", "send msg failed data %s", str2);
                }
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceSendDataToNetworkDevice", "JSON decode mUseWCLanDeviceServiceCmdId failed %s", e16);
            }
        }
    }
}
