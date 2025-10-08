package com.tencent.mm.plugin.setting.ui.setting;

/* loaded from: classes9.dex */
public class kl implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d */
    public final /* synthetic */ SettingsSwitchAccountUI f151751d;

    public kl(SettingsSwitchAccountUI settingsSwitchAccountUI) {
        this.f151751d = settingsSwitchAccountUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        int i16 = SettingsSwitchAccountUI.f151274w;
        this.f151751d.O6();
        return false;
    }
}
