package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.R;

/* loaded from: classes4.dex */
public final class sa implements p7 {

    /* renamed from: a */
    public final /* synthetic */ SettingsDelAuthUI f152005a;

    public sa(SettingsDelAuthUI settingsDelAuthUI) {
        this.f152005a = settingsDelAuthUI;
    }

    @Override // com.tencent.mm.plugin.setting.ui.setting.p7
    public void a(int i16, int i17, String str) {
        SettingsDelAuthUI settingsDelAuthUI = this.f152005a;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = settingsDelAuthUI.f150986g;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        tw4.u7.g(settingsDelAuthUI.getContext(), settingsDelAuthUI.getResources().getString(R.string.ipf));
    }

    @Override // com.tencent.mm.plugin.setting.ui.setting.p7
    public void onSuccess() {
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f152005a.f150986g;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        tw4.u7.h(this.f152005a.getContext(), this.f152005a.getResources().getString(R.string.iph));
        rd5.u0 u0Var = rd5.t0.f344539d;
        ra raVar = new ra(this.f152005a);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(raVar, 300L, false);
    }
}
