package com.tencent.mm.plugin.setting.ui.setting;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Process;
import com.tencent.mars.Mars;
import com.tencent.mm.autogen.events.SwitchAccountKillProcessEvent;

/* loaded from: classes9.dex */
public class ll extends BroadcastReceiver {

    /* renamed from: a */
    public final /* synthetic */ SettingsSwitchAccountUI f151789a;

    public ll(SettingsSwitchAccountUI settingsSwitchAccountUI) {
        this.f151789a = settingsSwitchAccountUI;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsSwitchAccountUI", "onReceive %s", intent.getAction());
        SettingsSwitchAccountUI settingsSwitchAccountUI = this.f151789a;
        settingsSwitchAccountUI.unregisterReceiver(settingsSwitchAccountUI.f151288u);
        String action = intent.getAction();
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (action == null) {
            action = "";
        }
        if (action.equals("action_kill_mm_process")) {
            rg0.j1.b();
            rg0.m.o();
            rg0.j1.i().l("switch account ,delay logout");
            Mars.onSingalCrash(0);
            com.tencent.mm.sdk.platformtools.m2.b();
            settingsSwitchAccountUI.finish();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsSwitchAccountUI", "try to kill mm pid %d", Integer.valueOf(Process.myPid()));
            new SwitchAccountKillProcessEvent().e();
        }
    }
}
