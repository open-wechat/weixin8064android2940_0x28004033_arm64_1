package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;

/* loaded from: classes9.dex */
public class oi implements pp4.g0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SettingsNotificationUI f151880a;

    public oi(SettingsNotificationUI settingsNotificationUI) {
        this.f151880a = settingsNotificationUI;
    }

    @Override // pp4.g0
    public void a(int i16, int i17, Intent intent) {
        boolean zR = ho.b.r();
        SettingsNotificationUI settingsNotificationUI = this.f151880a;
        if (!zR) {
            settingsNotificationUI.initView();
            return;
        }
        ho.l.n(true);
        settingsNotificationUI.initView();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(500L, 0L, 1L, false);
        nt0.k8.b(true, false);
    }
}
