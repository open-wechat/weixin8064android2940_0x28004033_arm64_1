package com.tencent.mm.plugin.account.ui;

import com.tencent.wxmm.v2helper;

/* loaded from: classes13.dex */
public class bg implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RegSetInfoUI f69441d;

    public bg(RegSetInfoUI regSetInfoUI) {
        this.f69441d = regSetInfoUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        String str;
        RegSetInfoUI regSetInfoUI = this.f69441d;
        String strTrim = regSetInfoUI.f69322f.getText().toString().trim();
        String strTrim2 = regSetInfoUI.f69321e.getText().toString().trim();
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strTrim) || com.tencent.mm.sdk.platformtools.x8.K0(strTrim2)) {
            str = strTrim;
        } else if (strTrim2.length() > 5) {
            strTrim = strTrim2.substring(0, 5);
            str = strTrim;
        } else {
            str = strTrim2;
        }
        String str2 = (com.tencent.mm.sdk.platformtools.x8.K0(str) || !com.tencent.mm.sdk.platformtools.x8.K0(strTrim2)) ? strTrim2 : str;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str) && regSetInfoUI.O6() && regSetInfoUI.Q6()) {
            int iM6 = regSetInfoUI.M6();
            String strL6 = regSetInfoUI.L6();
            rg0.j1.d().a(v2helper.EMethodSetIosMicAbCheckOff, regSetInfoUI);
            rg0.j1.d().g(new rz0.l1(strL6, regSetInfoUI.f69329p, iM6, str2, str, "", ""));
            regSetInfoUI.C.setVisibility(0);
        }
        return false;
    }
}
