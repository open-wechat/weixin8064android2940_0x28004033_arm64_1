package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.ui.base.preference.CheckBoxPreference;

/* loaded from: classes9.dex */
public class xi implements com.tencent.mm.ui.widget.dialog.x0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SettingsNotificationUI f152196a;

    public xi(SettingsNotificationUI settingsNotificationUI) {
        this.f152196a = settingsNotificationUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.x0
    public void a() {
        ho.l.n(true);
        SettingsNotificationUI settingsNotificationUI = this.f152196a;
        ((CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) settingsNotificationUI.f151183f).h("settings_new_msg_notification_switch")).W(true);
        settingsNotificationUI.initView();
    }
}
