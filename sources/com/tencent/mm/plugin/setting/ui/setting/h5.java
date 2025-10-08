package com.tencent.mm.plugin.setting.ui.setting;

/* loaded from: classes9.dex */
public final class h5 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a */
    public final /* synthetic */ SettingMessageRingtoneUI f151627a;

    public h5(SettingMessageRingtoneUI settingMessageRingtoneUI) {
        this.f151627a = settingMessageRingtoneUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        SettingMessageRingtoneUI settingMessageRingtoneUI = this.f151627a;
        if (z16) {
            SettingMessageRingtoneUI.L6(settingMessageRingtoneUI);
        } else {
            settingMessageRingtoneUI.finish();
        }
    }
}
