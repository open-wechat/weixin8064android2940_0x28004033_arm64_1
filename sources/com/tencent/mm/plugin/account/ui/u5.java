package com.tencent.mm.plugin.account.ui;

import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class u5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ LoginPasswordUI f69855d;

    public u5(LoginPasswordUI loginPasswordUI) {
        this.f69855d = loginPasswordUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = LoginPasswordUI.f69103y0;
        LoginPasswordUI loginPasswordUI = this.f69855d;
        loginPasswordUI.N6();
        w5 w5Var = loginPasswordUI.f69081u;
        com.tencent.mm.modelsimple.v0 v0Var = new com.tencent.mm.modelsimple.v0(w5Var.f69912b, w5Var.f69913c, loginPasswordUI.f69083w, 0);
        v0Var.f67290q = loginPasswordUI.E;
        v0Var.f67291r = loginPasswordUI.D;
        rg0.j1.d().g(v0Var);
        loginPasswordUI.f69079s = tw4.e1.P(loginPasswordUI, loginPasswordUI.getString(R.string.yv), loginPasswordUI.getString(R.string.gic), true, true, new v5(loginPasswordUI, v0Var));
    }
}
