package com.tencent.mm.plugin.setting.ui.setting;

/* loaded from: classes9.dex */
public class ri implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a */
    public final /* synthetic */ SettingsNotificationUI f151981a;

    public ri(SettingsNotificationUI settingsNotificationUI) {
        this.f151981a = settingsNotificationUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) throws Throwable {
        SettingsNotificationUI settingsNotificationUI = this.f151981a;
        if (!z16) {
            settingsNotificationUI.initView();
            return;
        }
        qi qiVar = new qi(this);
        String strA = po4.a.a();
        int i16 = SettingsNotificationUI.f151182n;
        settingsNotificationUI.M6(qiVar, strA);
    }
}
