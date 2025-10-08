package com.tencent.mm.plugin.setting.ui.setting;

/* loaded from: classes10.dex */
public class jg implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f151710d;

    /* renamed from: e */
    public final /* synthetic */ SettingsModifyAliasUI f151711e;

    public jg(SettingsModifyAliasUI settingsModifyAliasUI, int i16) {
        this.f151711e = settingsModifyAliasUI;
        this.f151710d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SettingsModifyAliasUI settingsModifyAliasUI = this.f151711e;
        Integer numValueOf = Integer.valueOf(settingsModifyAliasUI.f151130f.getHeight());
        int i16 = this.f151710d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsModifyAliasUI", "inputContainer.height: %d, screenHeight: %d", numValueOf, Integer.valueOf(i16));
        if (settingsModifyAliasUI.f151130f.getHeight() > i16) {
            settingsModifyAliasUI.f151134m.scrollBy(0, settingsModifyAliasUI.f151130f.getHeight() - i16);
        }
    }
}
