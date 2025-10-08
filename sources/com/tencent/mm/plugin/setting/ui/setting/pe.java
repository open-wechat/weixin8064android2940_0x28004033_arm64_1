package com.tencent.mm.plugin.setting.ui.setting;

import android.widget.TextView;

/* loaded from: classes13.dex */
public final class pe implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SettingsHearingAidVolumeConfirmUI f151908d;

    public pe(SettingsHearingAidVolumeConfirmUI settingsHearingAidVolumeConfirmUI) {
        this.f151908d = settingsHearingAidVolumeConfirmUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextView textView = this.f151908d.f151080h;
        if (textView != null) {
            textView.setVisibility(4);
        } else {
            kotlin.jvm.internal.o.o("tipsInfo");
            throw null;
        }
    }
}
