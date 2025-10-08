package com.tencent.mm.plugin.setting.ui.setting;

/* loaded from: classes9.dex */
public class f6 implements i40.f0 {
    public f6(SettingsAboutMicroMsgUI settingsAboutMicroMsgUI) {
    }

    @Override // i40.f0
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsAboutMicroMsgUI", "OpenLiteApp fail", null);
    }

    @Override // i40.f0
    public void success() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsAboutMicroMsgUI", "OpenLiteApp success", null);
    }
}
