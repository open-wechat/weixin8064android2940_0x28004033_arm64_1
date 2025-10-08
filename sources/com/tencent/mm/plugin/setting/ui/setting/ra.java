package com.tencent.mm.plugin.setting.ui.setting;

/* loaded from: classes4.dex */
public final class ra implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsDelAuthUI f151968d;

    public ra(SettingsDelAuthUI settingsDelAuthUI) {
        this.f151968d = settingsDelAuthUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SettingsDelAuthUI settingsDelAuthUI = this.f151968d;
        settingsDelAuthUI.setResult(-1);
        settingsDelAuthUI.finish();
    }
}
