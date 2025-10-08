package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.os.Bundle;

/* loaded from: classes7.dex */
public final class q5 implements ox0.b2 {

    /* renamed from: a */
    public boolean f176346a;

    @Override // ox0.b2
    public void a(Bundle bundle) {
        int i16;
        if (bundle != null && (i16 = bundle.getInt("result_key_action", -1)) >= 0) {
            int i17 = bundle.getInt("result_key_err_code", -1);
            String string = bundle.getString("result_key_err_msg");
            if (string == null) {
                string = "";
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenCustomerServiceChat", "openCustomerServiceChat startKfConversation onReceiveResult action: " + i16 + ", errCode: " + i17 + ", errMsg: " + string, null);
            r5 r5Var = r5.f176361d;
            if (i16 == 2) {
                r5Var.e(i17, string);
                return;
            }
            if (i16 == 3) {
                rd5.u0 u0Var = rd5.t0.f344539d;
                p5 p5Var = new p5(i17, string);
                long j16 = this.f176346a ? 0L : 600L;
                rd5.t0 t0Var = (rd5.t0) u0Var;
                t0Var.getClass();
                t0Var.z(p5Var, j16, false);
                return;
            }
            if (i16 == 4) {
                r5Var.e(i17, string);
            } else if (i16 == 5) {
                this.f176346a = true;
            } else {
                if (i16 != 6) {
                    return;
                }
                r5Var.e(i17, string);
            }
        }
    }
}
