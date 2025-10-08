package com.tencent.mm.plugin.setting.ui.setting;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public final class k5 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ SettingMessageRingtoneUI f151729d;

    public k5(SettingMessageRingtoneUI settingMessageRingtoneUI) {
        this.f151729d = settingMessageRingtoneUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        this.f151729d.finish();
    }
}
