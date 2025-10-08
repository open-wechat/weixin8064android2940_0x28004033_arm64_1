package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.R;

/* loaded from: classes4.dex */
public final class i8 implements p7 {

    /* renamed from: a */
    public final /* synthetic */ SettingsAuthUI f151660a;

    public i8(SettingsAuthUI settingsAuthUI) {
        this.f151660a = settingsAuthUI;
    }

    @Override // com.tencent.mm.plugin.setting.ui.setting.p7
    public void a(int i16, int i17, String str) {
        SettingsAuthUI settingsAuthUI = this.f151660a;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = settingsAuthUI.f150945u;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        tw4.u7.g(settingsAuthUI.getContext(), settingsAuthUI.getResources().getString(R.string.ipf));
    }

    @Override // com.tencent.mm.plugin.setting.ui.setting.p7
    public void onSuccess() {
        SettingsAuthUI settingsAuthUI = this.f151660a;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = settingsAuthUI.f150945u;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        tw4.u7.h(settingsAuthUI.getContext(), settingsAuthUI.getResources().getString(R.string.iph));
        y7 y7Var = settingsAuthUI.f150939o;
        boolean z16 = false;
        if (y7Var != null && y7Var.w(settingsAuthUI.f150944t)) {
            z16 = true;
        }
        if (z16) {
            settingsAuthUI.N6();
        }
    }
}
