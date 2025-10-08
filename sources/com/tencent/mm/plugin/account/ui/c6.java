package com.tencent.mm.plugin.account.ui;

import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class c6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ LoginSmsUI f69453d;

    public c6(LoginSmsUI loginSmsUI) {
        this.f69453d = loginSmsUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = LoginSmsUI.f69110x0;
        LoginSmsUI loginSmsUI = this.f69453d;
        loginSmsUI.N6();
        qu0.g gVar = new qu0.g(loginSmsUI.f69085y, 17, loginSmsUI.M.getText().toString().trim(), 0, "");
        gVar.f340169g = loginSmsUI.E;
        gVar.f340170h = loginSmsUI.D;
        rg0.j1.d().g(gVar);
        loginSmsUI.f69079s = tw4.e1.P(loginSmsUI, loginSmsUI.getString(R.string.yv), loginSmsUI.getString(R.string.gic), true, true, new d6(loginSmsUI, gVar));
    }
}
