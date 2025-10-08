package com.tencent.mm.recovery;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.util.Pair;
import com.tencent.mars.comm.PlatformComm;
import com.tencent.mm.app.h5;
import com.tencent.mm.app.z;
import com.tencent.mm.booter.o3;
import com.tencent.mm.booter.s;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.b3;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import dr4.d;
import dr4.f;
import dr4.g;
import dr4.h;
import dr4.j;
import dr4.l;
import he0.a;
import hr4.a0;
import hr4.b0;
import hr4.d0;
import hr4.n0;
import hr4.o0;
import hr4.r0;
import hr4.u;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import js4.i;
import nt0.jd;
import rg0.j1;
import vg0.c;

/* loaded from: classes11.dex */
public class RecoveryInitializer {
    private static final int RECOVERY_SETTING_DEBUG = 30000;
    private static final String TAG = "MicroMsg.recovery.initializer";

    public static boolean init(Context context) throws Throwable {
        boolean zIsStartWithActivity;
        ArrayList arrayList = new ArrayList();
        arrayList.add(Pair.create("getRemoteService", "(Lcom/google/android/gms/common/internal/IAccountAccessor;Ljava/util/Set;)V"));
        HashMap map = new HashMap();
        map.put("com/google/android/gms/common/internal/BaseGmsClient", arrayList);
        a.h().k(map, new j(context));
        if (n0.c(context, ":recovery")) {
            Thread.setDefaultUncaughtExceptionHandler(new f(context));
            try {
                a3.x(context);
                try {
                    a3.f181964e = i.e(context.getResources(), context, true);
                    k2.i(context);
                } catch (Throwable th6) {
                    u.c(TAG, "init MMResources fail", th6, new Object[0]);
                }
                c cVar = new c(":recovery", z.f51270a.getApplication(), z.f51270a);
                rd5.u.a(cVar.f381490c, new o3());
                cVar.f381494g = s.b(cVar.f381490c);
                j1.g(cVar);
                Context applicationContext = context.getApplicationContext();
                if (applicationContext == null) {
                    applicationContext = context;
                }
                b3.E = applicationContext;
                jd.h();
                PlatformComm.init(a3.f181960a, new q3(Looper.getMainLooper()));
                l.d(context);
                r0.a().e("diagnostic_mmkv_reset", new dr4.c("diagnostic_storage"));
                r0.a().e("jectl_mmkv_reset", new d("jectl_config"));
                h5 h5VarA = h5.a(cVar.f381490c);
                if (!x8.K0(h5VarA.f50853e)) {
                    cVar.f381494g.e(h5VarA.f50853e);
                }
            } catch (Throwable th7) {
                u.c(TAG, "recovery process init error", th7, new Object[0]);
                u.a(context);
            }
            return false;
        }
        if (!n0.c(context, "")) {
            return true;
        }
        a0 a0Var = new a0(context);
        a0Var.f264564e = 0L;
        a0Var.a();
        r0 r0VarA = r0.a();
        if (context != null) {
            r0VarA.f264619a = context;
        } else {
            r0VarA.getClass();
        }
        dr4.i iVar = new dr4.i();
        if (r0VarA.f264620b == null) {
            r0VarA.f264620b = new d0(r0VarA.b());
        }
        b0 b0Var = (b0) r0VarA.f264620b;
        iVar.f264558a = b0Var.f264579q;
        b0Var.f264571f.set(iVar);
        h hVar = new h();
        if (r0VarA.f264620b == null) {
            r0VarA.f264620b = new d0(r0VarA.b());
        }
        List list = (List) ((b0) r0VarA.f264620b).f264572g.get(1);
        if (list != null) {
            list.add(hVar);
        }
        g gVar = new g();
        if (r0VarA.f264620b == null) {
            r0VarA.f264620b = new d0(r0VarA.b());
        }
        List list2 = (List) ((b0) r0VarA.f264620b).f264572g.get(2);
        if (list2 != null) {
            list2.add(gVar);
        }
        if (r0.d(context)) {
            return true;
        }
        try {
            zIsStartWithActivity = isStartWithActivity(context);
        } catch (Throwable th8) {
            u.c(TAG, "check isStartWithActivity error", th8, new Object[0]);
            zIsStartWithActivity = false;
        }
        if (!zIsStartWithActivity) {
            u.b(TAG, "isStartWithActivity = false, skip recovery detect", new Object[0]);
            return true;
        }
        r0 r0VarA2 = r0.a();
        if (n0.c(r0VarA2.b(), "")) {
            Context contextB = r0VarA2.b();
            Bundle bundle = new Bundle();
            SharedPreferences sharedPreferences = contextB.getSharedPreferences("recovery_enable", 4);
            if (sharedPreferences == null) {
                throw new IllegalStateException("Persis#load() has not yet been called");
            }
            if (bundle.containsKey("enable") ? bundle.getBoolean("enable") : sharedPreferences.getBoolean("enable", true)) {
                if (r0VarA2.f264620b == null) {
                    r0VarA2.f264620b = new d0(r0VarA2.b());
                }
                ((d0) r0VarA2.f264620b).j();
            } else {
                o0.a(4, "MicroMsg.recovery", "Recovery is disabled, skip");
            }
        } else {
            o0.a(4, "MicroMsg.recovery", "not main proc, skip");
        }
        return true;
    }

    private static boolean isStartWithActivity(Context context) {
        boolean z16;
        boolean z17;
        boolean z18;
        BufferedReader bufferedReader;
        String line;
        List<ActivityManager.RunningTaskInfo> runningTasks;
        ActivityManager activityManager = (ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        if (activityManager == null || (runningTasks = activityManager.getRunningTasks(Integer.MAX_VALUE)) == null) {
            z16 = false;
        } else {
            for (ActivityManager.RunningTaskInfo runningTaskInfo : runningTasks) {
                if (runningTaskInfo.numActivities > 0) {
                    String packageName = context.getPackageName();
                    ComponentName componentName = runningTaskInfo.topActivity;
                    if (componentName != null && packageName.equals(componentName.getPackageName())) {
                        z16 = true;
                        break;
                    }
                }
            }
            z16 = false;
        }
        ActivityManager activityManager2 = (ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        if (activityManager2 != null) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager2.getRunningAppProcesses()) {
                if (runningAppProcessInfo.processName.startsWith(context.getPackageName())) {
                    o0.a(5, "MicroMsg.recovery.utils", "app importance = " + runningAppProcessInfo.importance);
                    if (runningAppProcessInfo.importance <= 100) {
                        z17 = true;
                        break;
                    }
                }
            }
            z17 = false;
        } else {
            z17 = false;
        }
        if (z17) {
            z18 = false;
        } else {
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream("/proc/self/cgroup")));
            } catch (Throwable unused) {
            }
            do {
                try {
                    line = bufferedReader.readLine();
                    if (line != null && !line.contains("top-app") && !line.contains("foreground")) {
                        if (line.contains("background")) {
                            break;
                        }
                    }
                    bufferedReader.close();
                    z18 = true;
                    break;
                } finally {
                }
            } while (!line.contains("restricted"));
            bufferedReader.close();
            z18 = false;
        }
        o0.a(5, "MicroMsg.recovery", "isTopActivity = " + z16 + ", appImportanceForeground = " + z17 + ", cgroupForeground = " + z18);
        return z16 && (z17 || z18);
    }
}
