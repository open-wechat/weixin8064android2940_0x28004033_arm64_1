package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class i9 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o9 f151661d;

    public i9(o9 o9Var) {
        this.f151661d = o9Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        o9 o9Var = this.f151661d;
        SettingsCareModeIntro settingsCareModeIntro = o9Var.f151871d;
        g4Var.d(settingsCareModeIntro.C, settingsCareModeIntro.getResources().getColor(R.color.f35373ac), o9Var.f151871d.getContext().getString(R.string.awg));
    }
}
