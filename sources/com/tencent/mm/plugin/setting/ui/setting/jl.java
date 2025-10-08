package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class jl implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Intent f151714d;

    /* renamed from: e */
    public final /* synthetic */ SettingsSwitchAccountUI f151715e;

    public jl(SettingsSwitchAccountUI settingsSwitchAccountUI, Intent intent) {
        this.f151715e = settingsSwitchAccountUI;
        this.f151714d = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        SettingsSwitchAccountUI settingsSwitchAccountUI = this.f151715e;
        ((sl) settingsSwitchAccountUI.f151289v).a(this.f151714d.getStringExtra("SWITCH_TO_USERNAME"));
        tw4.u7.makeText(settingsSwitchAccountUI.getContext(), settingsSwitchAccountUI.getString(R.string.ixe), 1).show();
    }
}
