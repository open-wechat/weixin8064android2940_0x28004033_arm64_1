package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class l5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SettingMessageRingtoneUI f151770d;

    public l5(SettingMessageRingtoneUI settingMessageRingtoneUI) {
        this.f151770d = settingMessageRingtoneUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SettingMessageRingtoneUI settingMessageRingtoneUI = this.f151770d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = settingMessageRingtoneUI.f150854i;
        if (r3Var != null) {
            r3Var.cancel();
        }
        tw4.u7.g(com.tencent.mm.sdk.platformtools.a3.f181960a, settingMessageRingtoneUI.getString(R.string.h82));
    }
}
