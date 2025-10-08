package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class l8 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsAuthUI f151773d;

    public l8(SettingsAuthUI settingsAuthUI) {
        this.f151773d = settingsAuthUI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        SettingsAuthUI settingsAuthUI = this.f151773d;
        g4Var.d(1, settingsAuthUI.getResources().getColor(R.color.f36314a31), settingsAuthUI.getResources().getString(R.string.ipd));
    }
}
