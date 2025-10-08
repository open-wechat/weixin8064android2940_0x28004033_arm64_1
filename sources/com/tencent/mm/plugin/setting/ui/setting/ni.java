package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.ui.base.preference.CheckBoxPreference;

/* loaded from: classes9.dex */
public class ni implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsNotificationUI f151852d;

    public ni(SettingsNotificationUI settingsNotificationUI) {
        this.f151852d = settingsNotificationUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        ho.l.o(true);
        SettingsNotificationUI settingsNotificationUI = this.f151852d;
        ((CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) settingsNotificationUI.f151183f).h("settings_new_voip_msg_invite_notification")).W(true);
        settingsNotificationUI.initView();
        nt0.k8.b(false, true);
    }
}
