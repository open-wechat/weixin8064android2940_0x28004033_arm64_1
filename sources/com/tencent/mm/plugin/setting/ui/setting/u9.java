package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class u9 implements y45.u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SettingsCareModeIntro f152062a;

    public u9(SettingsCareModeIntro settingsCareModeIntro) {
        this.f152062a = settingsCareModeIntro;
    }

    @Override // y45.u1
    public void onStatusChange(boolean z16) {
        SettingsCareModeIntro settingsCareModeIntro = this.f152062a;
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(settingsCareModeIntro.getContext());
        r1Var.g(settingsCareModeIntro.getContext().getResources().getString(R.string.f48772ij4));
        r1Var.a(true);
        r1Var.c(new s9(this, z16), new t9(this, z16));
        r1Var.o();
    }
}
