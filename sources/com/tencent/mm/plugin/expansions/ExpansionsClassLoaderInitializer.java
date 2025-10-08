package com.tencent.mm.plugin.expansions;

import android.app.ActivityManager;
import android.app.Application;
import android.os.Process;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class ExpansionsClassLoaderInitializer {
    private static final String TAG = "MicroMsg.ExpansionsClassLoaderInitializer";

    public void initializeClassLoader(Application application, ClassLoader classLoader) {
        String str;
        y.a(TAG, "[+] Enter initializeClassLoader.");
        String str2 = null;
        if (application != null) {
            int iMyPid = Process.myPid();
            Iterator<ActivityManager.RunningAppProcessInfo> it = ((ActivityManager) application.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningAppProcesses().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ActivityManager.RunningAppProcessInfo next = it.next();
                if (next.pid == iMyPid && (str = next.processName) != null && !str.equals("")) {
                    str2 = next.processName;
                    break;
                }
            }
        }
        if (str2.endsWith(":push")) {
            y.a(TAG, "[!] push process needn't initialize Expansions.");
        } else if (str2.endsWith(":isolated_process0")) {
            y.a(TAG, "[!] tbs isolated process cannot initialize Expansions.");
        } else {
            byte[] bArr = i0.f94206a;
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            Delivery.isEnabled();
        }
        y.a(TAG, "[+] Exit initializeClassLoader.");
    }
}
