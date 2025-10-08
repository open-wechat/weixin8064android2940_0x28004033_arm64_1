package com.tencent.mm.plugin.appbrand.widget.input;

import com.tenpay.miniapp.MiniAppSecureEditText;

/* loaded from: classes12.dex */
public final class w2 implements MiniAppSecureEditText.OnPasswdInputListener {

    /* renamed from: a */
    public final /* synthetic */ a3 f86447a;

    public w2(a3 a3Var) {
        this.f86447a = a3Var;
    }

    @Override // com.tenpay.miniapp.MiniAppSecureEditText.OnPasswdInputListener
    public final void onDone() {
        a3 a3Var = this.f86447a;
        a3Var.getMyTag$luggage_wxa_app_input_ext_release();
        y2 listener = a3Var.getListener();
        if (listener != null) {
            ((s2) listener).f86390a.u(true);
        }
    }
}
