package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.R;

/* loaded from: classes4.dex */
public final class va implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsDelAuthUI f152114d;

    public va(SettingsDelAuthUI settingsDelAuthUI) {
        this.f152114d = settingsDelAuthUI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        SettingsDelAuthUI settingsDelAuthUI = this.f152114d;
        g4Var.d(1, settingsDelAuthUI.getResources().getColor(R.color.f36314a31), settingsDelAuthUI.getResources().getString(R.string.ipd));
    }
}
