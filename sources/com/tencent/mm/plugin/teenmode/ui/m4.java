package com.tencent.mm.plugin.teenmode.ui;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public class m4 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsTeenModeMain f163169d;

    public m4(SettingsTeenModeMain settingsTeenModeMain) {
        this.f163169d = settingsTeenModeMain;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        SettingsTeenModeMain settingsTeenModeMain = this.f163169d;
        g4Var.d(0, settingsTeenModeMain.getResources().getColor(R.color.a2y), settingsTeenModeMain.getString(R.string.jrj));
    }
}
