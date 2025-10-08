package com.tencent.mm.plugin.teenmode.ui;

import android.widget.CompoundButton;

/* loaded from: classes7.dex */
public class n3 implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a */
    public final /* synthetic */ SettingsTeenModeIntro f163175a;

    public n3(SettingsTeenModeIntro settingsTeenModeIntro) {
        this.f163175a = settingsTeenModeIntro;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z16) {
        SettingsTeenModeIntro settingsTeenModeIntro = this.f163175a;
        if (z16) {
            settingsTeenModeIntro.f162946e.setEnabled(true);
        } else {
            settingsTeenModeIntro.f162946e.setEnabled(false);
        }
    }
}
