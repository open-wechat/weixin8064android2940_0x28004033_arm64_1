package com.tencent.xweb;

import android.content.SharedPreferences;
import android.text.TextUtils;
import gg5.w3;
import gg5.x3;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public abstract class t1 {

    /* renamed from: a */
    public static Boolean f204587a;

    /* renamed from: b */
    public static String f204588b;

    public static void a() {
        SharedPreferences sharedPreferencesD = x3.d();
        if (sharedPreferencesD == null) {
            w3.g("XWebChildProcessMonitor", "checkSwitchToSysIfNeed, getSharedPreferencesForMultiProcess return null");
            return;
        }
        if (!sharedPreferencesD.contains("SP_KEY_DISABLE_MULTI_PROCESS_STATE") || sharedPreferencesD.getBoolean("SP_KEY_DISABLE_MULTI_PROCESS_STATE", false)) {
            return;
        }
        int iD = d();
        int iB = b();
        w3.f("XWebChildProcessMonitor", "checkSwitchToSysIfNeed, configCount:" + iB + ", currentCount:" + iD);
        if (iD > iB) {
            w3.g("XWebChildProcessMonitor", "checkSwitchToSysIfNeed, switch to sys");
            m(true, "DowngradeCrashCount");
        }
    }

    public static int b() {
        return b.m().i("child_process_crash_watch_count", "tools", 5);
    }

    public static int c() {
        return b.m().i("child_process_crash_watch_time", "tools", 1440) * 60 * 1000;
    }

    public static int d() {
        SharedPreferences sharedPreferencesD = x3.d();
        if (sharedPreferencesD != null) {
            return sharedPreferencesD.getInt(e(), 0);
        }
        return 0;
    }

    public static String e() {
        String str = f204588b;
        if (str != null) {
            return str;
        }
        f204588b = "SP_KEY_CHILD_PROCESS_CRASH_COUNT_" + new SimpleDateFormat("yyyyMMdd").format(new Date());
        w3.f("XWebChildProcessMonitor", "getCrashCountKeyForToday, crashCountKeyForToday:" + f204588b);
        SharedPreferences sharedPreferencesD = x3.d();
        if (sharedPreferencesD != null) {
            for (String str2 : sharedPreferencesD.getAll().keySet()) {
                if (str2.startsWith("SP_KEY_CHILD_PROCESS_CRASH_COUNT_") && !f204588b.equals(str2)) {
                    sharedPreferencesD.edit().remove(str2).apply();
                }
            }
        }
        return f204588b;
    }

    public static synchronized boolean f() {
        SharedPreferences sharedPreferencesD = x3.d();
        if (!XWalkEnvironment.l().equalsIgnoreCase(XWalkEnvironment.getProcessName())) {
            return false;
        }
        return sharedPreferencesD.getBoolean("SP_KEY_SWITCH_TO_SYS", false);
    }

    public static boolean g() {
        SharedPreferences sharedPreferencesD = x3.d();
        if (sharedPreferencesD == null || !sharedPreferencesD.contains("SP_KEY_CHILD_PROCESS_CRASH_KEY")) {
            return false;
        }
        String string = sharedPreferencesD.getString("SP_KEY_CHILD_PROCESS_CRASH_KEY", "");
        String str = "SP_KEY_CHILD_PROCESS_CRASH_VERSION_" + XWalkEnvironment.d();
        w3.g("XWebChildProcessMonitor", "hasChildProcessCrash, savedVersion:" + string + ", childProcessCrashVersion:" + str);
        return string.equalsIgnoreCase(str);
    }

    public static synchronized void h() {
        SharedPreferences sharedPreferencesD = x3.d();
        if (sharedPreferencesD != null) {
            int i16 = sharedPreferencesD.getInt(e(), 0) + 1;
            w3.f("XWebChildProcessMonitor", "increaseCrashCount, new crash count:" + i16);
            sharedPreferencesD.edit().putInt(e(), i16).apply();
            a();
        }
    }

    public static synchronized void i() {
        SharedPreferences sharedPreferencesD = x3.d();
        if (sharedPreferencesD != null && gg5.b1.c()) {
            w3.f("XWebChildProcessMonitor", "init, remove disable multi process state & switch to sys flag");
            sharedPreferencesD.edit().remove("SP_KEY_DISABLE_MULTI_PROCESS_STATE").apply();
            sharedPreferencesD.edit().remove("SP_KEY_SWITCH_TO_SYS").apply();
        }
    }

    public static void j(String str) {
        SharedPreferences sharedPreferencesD = x3.d();
        if (sharedPreferencesD != null) {
            sharedPreferencesD.edit().remove("SP_KEY_CHILD_PROCESS_CRASH_KEY").apply();
            String str2 = "SP_KEY_CHILD_PROCESS_CRASH_VERSION_" + XWalkEnvironment.d();
            if (TextUtils.isEmpty(str)) {
                str = "DowngradeChildProcessCrash";
            }
            w3.g("XWebChildProcessMonitor", "recordChildProcessCrash, crashType:" + str + ", childProcessCrashVersion:" + str2);
            sharedPreferencesD.edit().putString("SP_KEY_CHILD_PROCESS_CRASH_KEY", str2).apply();
            dg5.k.a(4, d(), b(), c(), str);
        }
    }

    public static synchronized void k(boolean z16) {
        SharedPreferences sharedPreferencesD;
        if (XWalkEnvironment.l().equalsIgnoreCase(XWalkEnvironment.getProcessName()) && (sharedPreferencesD = x3.d()) != null) {
            w3.f("XWebChildProcessMonitor", "saveDisableMultiProcessStateIfNeed, value:" + z16);
            sharedPreferencesD.edit().putBoolean("SP_KEY_DISABLE_MULTI_PROCESS_STATE", z16).apply();
        }
    }

    public static void l(boolean z16) {
        SharedPreferences sharedPreferencesD = x3.d();
        if (sharedPreferencesD != null) {
            w3.g("XWebChildProcessMonitor", "setMaybeWxdk, flag:" + z16);
            sharedPreferencesD.edit().putBoolean("SP_KEY_MAYBE_WXDK", z16).apply();
            XWalkEnvironment.a("WXDK_USER");
        }
    }

    public static synchronized void m(boolean z16, String str) {
        SharedPreferences sharedPreferencesD = x3.d();
        if (sharedPreferencesD != null) {
            sharedPreferencesD.edit().putBoolean("SP_KEY_SWITCH_TO_SYS", z16).apply();
        }
        if (TextUtils.isEmpty(str)) {
            str = "DowngradeSys";
        }
        w3.g("XWebChildProcessMonitor", "setShouldSwitchToSys, flag:" + z16 + ", crashType:" + str);
        if (z16) {
            dg5.k.a(3, d(), b(), c(), str);
        }
    }
}
