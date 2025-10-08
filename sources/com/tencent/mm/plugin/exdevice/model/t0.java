package com.tencent.mm.plugin.exdevice.model;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class t0 implements b2 {

    /* renamed from: a */
    public final /* synthetic */ z0 f93521a;

    public t0(z0 z0Var) {
        this.f93521a = z0Var;
    }

    @Override // com.tencent.mm.plugin.exdevice.model.b2
    public void a(int i16, Object... objArr) throws JSONException {
        z0 z0Var = this.f93521a;
        if (i16 != 15 || objArr == null || objArr.length < 2) {
            return;
        }
        Object obj = objArr[0];
        if ((obj instanceof Integer) && (objArr[1] instanceof byte[])) {
            int iIntValue = ((Integer) obj).intValue();
            try {
                int i17 = new JSONObject(new String((byte[]) objArr[1])).getInt("progress");
                p.k((String) z0Var.P.get(Integer.valueOf(iIntValue)), i17);
                if (i17 >= 100) {
                    z0Var.P.remove(Integer.valueOf(iIntValue));
                }
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceSendDataToNetworkDevice", "JSON decode failed in file transfer update callback %s", e16);
            }
        }
    }
}
