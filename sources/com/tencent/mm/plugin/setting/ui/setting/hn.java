package com.tencent.mm.plugin.setting.ui.setting;

/* loaded from: classes9.dex */
public class hn implements x20.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SettingsUI f151648a;

    public hn(SettingsUI settingsUI) {
        this.f151648a = settingsUI;
    }

    @Override // x20.j
    public void a(com.tencent.mm.storage.y2 y2Var, int i16, String str) {
        if (y2Var == null || y2Var != com.tencent.mm.storage.y2.NEW_BANDAGE_DATASOURCE_DEVICE_PROTECT_STRING_SYNC) {
            return;
        }
        int i17 = SettingsUI.C;
        this.f151648a.c7();
    }

    @Override // x20.j
    public void b(int i16, int i17, String str) {
        if (i16 == 262145 || i16 == 262157 || i16 == 262158 || i16 == 262164) {
            int i18 = SettingsUI.C;
            this.f151648a.f7();
        }
    }
}
