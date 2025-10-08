package com.tencent.mm.plugin.account.ui;

import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class de implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f69485d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RegByMobileRegAIOUI f69486e;

    public de(RegByMobileRegAIOUI regByMobileRegAIOUI, String str) {
        this.f69486e = regByMobileRegAIOUI;
        this.f69485d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        String str;
        String str2 = this.f69485d;
        int i17 = RegByMobileRegAIOUI.X;
        RegByMobileRegAIOUI regByMobileRegAIOUI = this.f69486e;
        regByMobileRegAIOUI.getClass();
        qu0.g gVar = new qu0.g(str2, 12, "", 0, "");
        gVar.f340168f = regByMobileRegAIOUI.f69257e;
        regByMobileRegAIOUI.f69268s = tw4.e1.P(regByMobileRegAIOUI, regByMobileRegAIOUI.getString(R.string.f46545yv), regByMobileRegAIOUI.getString(R.string.f46576zq), true, true, new ee(regByMobileRegAIOUI, gVar));
        String strH = com.tencent.mm.sdk.platformtools.g5.h(regByMobileRegAIOUI.O6().trim());
        String str3 = regByMobileRegAIOUI.f69269t;
        if (str3 == null || regByMobileRegAIOUI.f69270u == null || strH.equals(str3) || !strH.equals(regByMobileRegAIOUI.f69270u)) {
            String str4 = regByMobileRegAIOUI.f69269t;
            i16 = (str4 == null || (str = regByMobileRegAIOUI.f69270u) == null || str.equals(str4) || strH.equals(regByMobileRegAIOUI.f69270u)) ? 0 : 2;
        } else {
            i16 = 1;
        }
        regByMobileRegAIOUI.f69269t = com.tencent.mm.sdk.platformtools.g5.h(regByMobileRegAIOUI.O6().trim());
        int i18 = regByMobileRegAIOUI.E;
        com.tencent.mm.network.v0 v0Var = gVar.f340166d;
        ((tq4.tg) v0Var.getReqObj()).f366669a.f412486s = i18;
        ((tq4.tg) v0Var.getReqObj()).f366669a.f412487t = i16;
        regByMobileRegAIOUI.E++;
        ot4.d.c(new fe(regByMobileRegAIOUI, gVar, regByMobileRegAIOUI.D.getText().toString(), str2, com.tencent.mm.sdk.platformtools.z2.a(regByMobileRegAIOUI.f69275z.getText().toString())), "reg_permchk", 7);
    }
}
