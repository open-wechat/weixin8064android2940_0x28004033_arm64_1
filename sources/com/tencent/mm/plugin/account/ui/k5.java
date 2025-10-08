package com.tencent.mm.plugin.account.ui;

import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class k5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LoginIndepPass f69654d;

    public k5(LoginIndepPass loginIndepPass) {
        this.f69654d = loginIndepPass;
    }

    @Override // java.lang.Runnable
    public void run() {
        String strC = w5.c();
        String strD = w5.d();
        int i16 = LoginIndepPass.f69089u;
        LoginIndepPass loginIndepPass = this.f69654d;
        loginIndepPass.getClass();
        if (com.tencent.mm.sdk.platformtools.x8.K0(strC)) {
            tw4.e1.i(loginIndepPass, R.string.k6d, R.string.f48238gi1);
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(strD)) {
            tw4.e1.i(loginIndepPass, R.string.k67, R.string.f48238gi1);
            return;
        }
        loginIndepPass.f69090e.setText(strD);
        loginIndepPass.hideVKB();
        rg0.j1.d().a(701, loginIndepPass);
        rg0.j1.d().a(252, loginIndepPass);
        com.tencent.mm.modelsimple.v0 v0Var = new com.tencent.mm.modelsimple.v0(strC, strD, (String) null, 1);
        rg0.j1.d().g(v0Var);
        loginIndepPass.f69091f = tw4.e1.P(loginIndepPass, loginIndepPass.getString(R.string.f46545yv), loginIndepPass.getString(R.string.gic), true, true, new t4(loginIndepPass, v0Var));
    }
}
