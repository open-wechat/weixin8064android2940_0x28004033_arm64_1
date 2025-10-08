package com.tencent.mm.plugin.account.ui;

import com.tencent.mm.R;
import wq4.ju5;

/* loaded from: classes13.dex */
public class x2 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LoginByMobileSendSmsUI f69940d;

    public x2(LoginByMobileSendSmsUI loginByMobileSendSmsUI) {
        this.f69940d = loginByMobileSendSmsUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        LoginByMobileSendSmsUI loginByMobileSendSmsUI = this.f69940d;
        int i16 = loginByMobileSendSmsUI.D;
        if (i16 <= 0) {
            loginByMobileSendSmsUI.f69065y.setText(R.string.hwk);
            loginByMobileSendSmsUI.f69065y.setEnabled(true);
            return false;
        }
        loginByMobileSendSmsUI.f69065y.setText(loginByMobileSendSmsUI.getString(R.string.hwt, Integer.valueOf(i16)));
        int i17 = loginByMobileSendSmsUI.D - 1;
        loginByMobileSendSmsUI.D = i17;
        if (i17 % 4 == 0) {
            loginByMobileSendSmsUI.f69063w++;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LoginByMobileSendSmsUI", "try checkSmsResult, querySmsCount=" + loginByMobileSendSmsUI.f69063w, null);
            if (loginByMobileSendSmsUI.f69063w <= 4 && loginByMobileSendSmsUI.C) {
                qu0.g gVar = new qu0.g(loginByMobileSendSmsUI.f69048e, 17, "", 0, "");
                com.tencent.mm.network.v0 v0Var = gVar.f340166d;
                ((tq4.tg) v0Var.getReqObj()).f366669a.f412489v = 1;
                int i18 = loginByMobileSendSmsUI.f69063w;
                int i19 = i18 == 4 ? 1 : 0;
                ju5 ju5Var = new ju5();
                ju5Var.f402700d = i18;
                ju5Var.f402701e = i19;
                ((tq4.tg) v0Var.getReqObj()).f366669a.A = ju5Var;
                String str = loginByMobileSendSmsUI.f69055o;
                if (str != null) {
                    gVar.f340169g = str;
                }
                String str2 = loginByMobileSendSmsUI.f69056p;
                if (str2 != null) {
                    gVar.f340170h = str2;
                }
                rg0.j1.d().g(gVar);
                loginByMobileSendSmsUI.C = false;
            }
        }
        return true;
    }
}
