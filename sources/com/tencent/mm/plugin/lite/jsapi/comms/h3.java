package com.tencent.mm.plugin.lite.jsapi.comms;

import android.os.Bundle;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class h3 implements ox0.b2 {

    /* renamed from: a */
    public boolean f135065a;

    /* renamed from: b */
    public final /* synthetic */ i3 f135066b;

    public h3(i3 i3Var) {
        this.f135066b = i3Var;
    }

    @Override // ox0.b2
    public void a(Bundle bundle) throws JSONException {
        int i16;
        if (bundle != null && (i16 = bundle.getInt("result_key_action", -1)) >= 0) {
            int i17 = bundle.getInt("result_key_err_code", -1);
            String string = bundle.getString("result_key_err_msg", "");
            com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiOpenCustomerServiceChatForFakeNative", "openCustomerServiceChat onReceiveResult action: " + i16 + ", errCode: " + i17 + ", errMsg: " + string, null);
            if (i16 != 3) {
                if (i16 != 5) {
                    this.f135066b.f134947f.a(string);
                    return;
                } else {
                    this.f135065a = true;
                    return;
                }
            }
            rd5.u0 u0Var = rd5.t0.f344539d;
            g3 g3Var = new g3(this.f135066b);
            long j16 = this.f135065a ? 0L : 1000L;
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(g3Var, j16, false);
        }
    }
}
