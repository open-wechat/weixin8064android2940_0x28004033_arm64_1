package com.tencent.mm.plugin.account.ui;

import com.tencent.mm.R;
import wq4.ju5;

/* loaded from: classes13.dex */
public class we implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RegByMobileSendSmsUI f69930d;

    public we(RegByMobileSendSmsUI regByMobileSendSmsUI) {
        this.f69930d = regByMobileSendSmsUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        RegByMobileSendSmsUI regByMobileSendSmsUI = this.f69930d;
        int i16 = regByMobileSendSmsUI.f69289u;
        if (i16 <= 0) {
            regByMobileSendSmsUI.f69286r.setText(R.string.hwk);
            regByMobileSendSmsUI.f69286r.setEnabled(true);
            return false;
        }
        regByMobileSendSmsUI.f69286r.setText(regByMobileSendSmsUI.getString(R.string.hwt, Integer.valueOf(i16)));
        int i17 = regByMobileSendSmsUI.f69289u - 1;
        regByMobileSendSmsUI.f69289u = i17;
        if (i17 % 4 == 0) {
            int i18 = regByMobileSendSmsUI.f69284p + 1;
            regByMobileSendSmsUI.f69284p = i18;
            if (i18 <= 4 && regByMobileSendSmsUI.f69288t) {
                qu0.g gVar = new qu0.g(regByMobileSendSmsUI.f69276e, 15, "", 0, "");
                String stringExtra = regByMobileSendSmsUI.getIntent().getStringExtra("KForceMobileMsgId");
                if (stringExtra == null) {
                    stringExtra = "";
                }
                gVar.f340168f = stringExtra;
                com.tencent.mm.network.v0 v0Var = gVar.f340166d;
                ((tq4.tg) v0Var.getReqObj()).f366669a.f412489v = 1;
                gVar.V(regByMobileSendSmsUI.f69279h);
                int i19 = regByMobileSendSmsUI.f69284p;
                int i26 = i19 == 4 ? 1 : 0;
                ju5 ju5Var = new ju5();
                ju5Var.f402700d = i19;
                ju5Var.f402701e = i26;
                ((tq4.tg) v0Var.getReqObj()).f366669a.A = ju5Var;
                rg0.j1.d().g(gVar);
                regByMobileSendSmsUI.f69288t = false;
            }
        }
        return true;
    }
}
