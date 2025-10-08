package com.tencent.mm.plugin.wepkg.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import com.tencent.mm.plugin.wepkg.model.WepkgCrossProcessTask;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes6.dex */
public abstract class n {

    /* renamed from: b */
    public static volatile q3 f178286b;

    /* renamed from: a */
    public static final Object f178285a = new Object();

    /* renamed from: c */
    public static final Set f178287c = new HashSet();

    public static void a(String str, com.tencent.mm.plugin.wepkg.model.a aVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        WepkgCrossProcessTask wepkgCrossProcessTask = new WepkgCrossProcessTask();
        wepkgCrossProcessTask.f178127h = 1001;
        wepkgCrossProcessTask.f178133q = str;
        if (a3.q()) {
            d().postToWorker(new l(wepkgCrossProcessTask, aVar));
        } else {
            wepkgCrossProcessTask.f178134r = new m(jCurrentTimeMillis, aVar, wepkgCrossProcessTask);
            wepkgCrossProcessTask.d();
        }
    }

    public static boolean b(String str) {
        try {
            r6 r6Var = new r6(z7.a(str));
            if (r6Var.m() && r6Var.w()) {
                return true;
            }
            r6Var.H();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static String c(String str, String str2) {
        return rj.k.g((str + "_" + str2).getBytes());
    }

    public static q3 d() {
        if (f178286b == null) {
            synchronized (f178285a) {
                if (f178286b == null) {
                    f178286b = new q3("WebviewCache#WorkerThread");
                }
            }
        }
        return f178286b;
    }

    public static boolean e(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return false;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.importance == 100) {
                if (runningAppProcessInfo.processName.equals(a3.f181961b)) {
                    return true;
                }
                if (runningAppProcessInfo.processName.equals(a3.f181961b + ":tools")) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean f(String str) {
        if (x8.K0(ec0.i.a(str))) {
            return false;
        }
        SharedPreferences sharedPreferences = a3.f181960a.getSharedPreferences("we_pkg_sp", 4);
        if (sharedPreferences != null && sharedPreferences.getBoolean("disable_we_pkg", false)) {
            m2.j("MicroMsg.Wepkg.WepkgUtil", "disable wepkg", null);
            a.c("EnterWeb", str, ec0.i.a(str), null, 0L, 0L, a.d(11));
            return false;
        }
        if (!com.tencent.mm.plugin.game.commlib.i.a()) {
            return true;
        }
        m2.j("MicroMsg.Wepkg.WepkgUtil", "config wepkg disable", null);
        a.c("EnterWeb", str, ec0.i.a(str), null, 0L, 0L, a.d(12));
        return false;
    }
}
