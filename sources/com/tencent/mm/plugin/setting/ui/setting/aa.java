package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.R;

/* loaded from: classes4.dex */
public class aa implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsCareModeIntro f151381d;

    public aa(SettingsCareModeIntro settingsCareModeIntro) {
        this.f151381d = settingsCareModeIntro;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        SettingsCareModeIntro settingsCareModeIntro = this.f151381d;
        g4Var.d(settingsCareModeIntro.D, settingsCareModeIntro.getResources().getColor(R.color.f35373ac), settingsCareModeIntro.getContext().getString(R.string.lsj));
    }
}
