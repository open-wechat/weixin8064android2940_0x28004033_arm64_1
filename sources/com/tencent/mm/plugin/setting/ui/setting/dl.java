package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;

/* loaded from: classes7.dex */
public class dl implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f151502d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SettingsSnsPrivacyUI f151503e;

    public dl(SettingsSnsPrivacyUI settingsSnsPrivacyUI, int i16) {
        this.f151503e = settingsSnsPrivacyUI;
        this.f151502d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SettingsSnsPrivacyUI settingsSnsPrivacyUI = this.f151503e;
        View viewX = ((com.tencent.mm.ui.base.preference.b) settingsSnsPrivacyUI.f151259e).x(this.f151502d, settingsSnsPrivacyUI.getListView());
        if (viewX != null) {
            h15.a.a(settingsSnsPrivacyUI.getContext(), viewX);
        }
    }
}
