package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;

/* loaded from: classes7.dex */
public class fk implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f151573d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SettingsPrivacyUI f151574e;

    public fk(SettingsPrivacyUI settingsPrivacyUI, int i16) {
        this.f151574e = settingsPrivacyUI;
        this.f151573d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SettingsPrivacyUI settingsPrivacyUI = this.f151574e;
        View viewX = ((com.tencent.mm.ui.base.preference.b) settingsPrivacyUI.f151204f).x(this.f151573d, settingsPrivacyUI.getListView());
        if (viewX != null) {
            h15.a.a(settingsPrivacyUI.getContext(), viewX);
        }
    }
}
