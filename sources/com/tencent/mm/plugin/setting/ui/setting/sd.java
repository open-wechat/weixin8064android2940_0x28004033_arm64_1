package com.tencent.mm.plugin.setting.ui.setting;

/* loaded from: classes7.dex */
public final class sd implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SettingsHearingAidTestUI f152009a;

    public sd(SettingsHearingAidTestUI settingsHearingAidTestUI) {
        this.f152009a = settingsHearingAidTestUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        if (z16) {
            SettingsHearingAidTestUI settingsHearingAidTestUI = this.f152009a;
            SettingsHearingAidTestUI.K6(settingsHearingAidTestUI);
            settingsHearingAidTestUI.finish();
        }
    }
}
