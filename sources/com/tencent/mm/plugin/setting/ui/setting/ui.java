package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;

/* loaded from: classes8.dex */
public class ui implements com.tencent.mm.ui.base.preference.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SettingsNotificationUI f152069a;

    public ui(SettingsNotificationUI settingsNotificationUI) {
        this.f152069a = settingsNotificationUI;
    }

    @Override // com.tencent.mm.ui.base.preference.d
    public void a(View view) {
        SettingsNotificationUI settingsNotificationUI = this.f152069a;
        if (settingsNotificationUI.f151185h) {
            return;
        }
        settingsNotificationUI.f151185h = true;
        rd5.u0 u0Var = rd5.t0.f344539d;
        ti tiVar = new ti(this, view);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(tiVar, 300L, false);
    }
}
