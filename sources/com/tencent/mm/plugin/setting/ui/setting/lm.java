package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class lm implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsTrustFriendUI f151790d;

    public lm(SettingsTrustFriendUI settingsTrustFriendUI) {
        this.f151790d = settingsTrustFriendUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = SettingsTrustFriendUI.f151321o;
        SettingsTrustFriendUI settingsTrustFriendUI = this.f151790d;
        settingsTrustFriendUI.getClass();
        lp3.b0 b0Var = new lp3.b0();
        rg0.j1.d().g(b0Var);
        settingsTrustFriendUI.f151328n = tw4.e1.P(settingsTrustFriendUI, settingsTrustFriendUI.getString(R.string.f46357tj), settingsTrustFriendUI.getString(R.string.ggc), false, true, new mm(settingsTrustFriendUI, b0Var));
    }
}
