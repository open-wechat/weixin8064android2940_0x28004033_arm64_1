package com.tencent.mm.plugin.wallet_core.id_verify;

/* loaded from: classes10.dex */
public class u1 implements z95.i0 {

    /* renamed from: d */
    public final /* synthetic */ WcPayRealnameVerifyCodeUI f169482d;

    public u1(WcPayRealnameVerifyCodeUI wcPayRealnameVerifyCodeUI) {
        this.f169482d = wcPayRealnameVerifyCodeUI;
    }

    @Override // z95.i0
    public void onInputValidChange(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WcPayRealNameVerifyCodeUI", "phone valid change: %s", Boolean.valueOf(z16));
        WcPayRealnameVerifyCodeUI wcPayRealnameVerifyCodeUI = this.f169482d;
        if (!wcPayRealnameVerifyCodeUI.f169249e.n() || wcPayRealnameVerifyCodeUI.f169258q) {
            wcPayRealnameVerifyCodeUI.f169251g.setEnabled(false);
        } else {
            wcPayRealnameVerifyCodeUI.f169251g.setEnabled(true);
        }
        WcPayRealnameVerifyCodeUI.L6(wcPayRealnameVerifyCodeUI);
    }
}
