package com.tencent.mm.plugin.setting.ui.setting;

import android.app.ActivityManager;
import com.tencent.tinker.loader.hotplug.EnvConsts;

/* loaded from: classes9.dex */
public class p2 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FakeSwitchAccountUI f151893d;

    public p2(FakeSwitchAccountUI fakeSwitchAccountUI) {
        this.f151893d = fakeSwitchAccountUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        int i16;
        int i17 = FakeSwitchAccountUI.f150771q;
        FakeSwitchAccountUI fakeSwitchAccountUI = this.f151893d;
        try {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) fakeSwitchAccountUI.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningAppProcesses()) {
                if (runningAppProcessInfo.processName.equals(com.tencent.mm.sdk.platformtools.a3.f181961b)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FakeSwitchAccountUI", "process %s, %s", runningAppProcessInfo.processName, Integer.valueOf(runningAppProcessInfo.pid));
                    i16 = runningAppProcessInfo.pid;
                    break;
                }
            }
        } catch (Error e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FakeSwitchAccountUI", "isMMProcessExist Error: " + e16.toString(), null);
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FakeSwitchAccountUI", "isMMProcessExist Exception: " + e17.toString(), null);
        }
        i16 = 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FakeSwitchAccountUI", "oldPid %d, mm pid %d", Integer.valueOf(fakeSwitchAccountUI.f150777m), Integer.valueOf(i16));
        int i18 = fakeSwitchAccountUI.f150777m;
        if (i18 == 0 || i16 == 0 || i18 == i16) {
            int i19 = fakeSwitchAccountUI.f150779o + 1;
            fakeSwitchAccountUI.f150779o = i19;
            if (i19 <= 20) {
                return true;
            }
            FakeSwitchAccountUI.K6(fakeSwitchAccountUI);
            return false;
        }
        int i26 = fakeSwitchAccountUI.f150779o;
        if (i26 < 1) {
            fakeSwitchAccountUI.f150779o = i26 + 1;
            return true;
        }
        FakeSwitchAccountUI.K6(fakeSwitchAccountUI);
        return false;
    }
}
