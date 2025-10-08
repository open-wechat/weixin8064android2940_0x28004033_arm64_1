package com.tencent.mm.plugin.setting.ui.setting;

import java.util.concurrent.Future;

/* loaded from: classes9.dex */
public final class o5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingMessageRingtoneUI f151867d;

    public o5(SettingMessageRingtoneUI settingMessageRingtoneUI) {
        this.f151867d = settingMessageRingtoneUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SettingMessageRingtoneUI settingMessageRingtoneUI = this.f151867d;
        Future future = settingMessageRingtoneUI.f150850e;
        if (future != null) {
            future.cancel(false);
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var = settingMessageRingtoneUI.f150854i;
        if (r3Var != null) {
            r3Var.hide();
        }
    }
}
