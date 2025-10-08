package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.ui.base.preference.CheckBoxPreference;

/* loaded from: classes9.dex */
public class yi implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsNotificationUI f152240d;

    public yi(SettingsNotificationUI settingsNotificationUI) {
        this.f152240d = settingsNotificationUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        ho.l.n(true);
        SettingsNotificationUI settingsNotificationUI = this.f152240d;
        ((CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) settingsNotificationUI.f151183f).h("settings_new_msg_notification_switch")).W(true);
        settingsNotificationUI.initView();
    }
}
