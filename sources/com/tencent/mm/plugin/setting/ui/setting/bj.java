package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.ui.base.preference.CheckBoxPreference;

/* loaded from: classes9.dex */
public class bj implements com.tencent.mm.ui.widget.dialog.x0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SettingsNotificationUI f151426a;

    public bj(SettingsNotificationUI settingsNotificationUI) {
        this.f151426a = settingsNotificationUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.x0
    public void a() {
        ho.l.o(true);
        SettingsNotificationUI settingsNotificationUI = this.f151426a;
        ((CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) settingsNotificationUI.f151183f).h("settings_new_voip_msg_invite_notification")).W(true);
        settingsNotificationUI.initView();
        nt0.k8.b(false, true);
    }
}
