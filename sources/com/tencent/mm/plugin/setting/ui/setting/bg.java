package com.tencent.mm.plugin.setting.ui.setting;

/* loaded from: classes9.dex */
public class bg implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsManageFindOtherServiceUI f151424d;

    public bg(SettingsManageFindOtherServiceUI settingsManageFindOtherServiceUI) {
        this.f151424d = settingsManageFindOtherServiceUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f151424d.finish();
    }
}
