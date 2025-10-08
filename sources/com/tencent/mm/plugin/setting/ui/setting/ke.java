package com.tencent.mm.plugin.setting.ui.setting;

import android.widget.TextView;

/* loaded from: classes14.dex */
public final class ke implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SettingsHearingAidTestUI f151741d;

    public ke(SettingsHearingAidTestUI settingsHearingAidTestUI) {
        this.f151741d = settingsHearingAidTestUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextView textView = this.f151741d.f151056f;
        if (textView != null) {
            textView.setVisibility(4);
        } else {
            kotlin.jvm.internal.o.o("tipsInfo");
            throw null;
        }
    }
}
