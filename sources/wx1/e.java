package wx1;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public abstract class e {
    public static final boolean a(String str) {
        return o.b("FinderHomeAffinityUI", str) || o.b("com.tencent.mm.plugin.finder.ui.FinderHomeAffinityUI", str);
    }

    public static final boolean b(String str) {
        return o.b("com.tencent.mm.plugin.finder.ui.FinderShareFeedAffinityUI", str) || o.b("FinderShareFeedAffinityUI", str);
    }

    public static final boolean c(String str) {
        return o.b("FinderShareFeedRelUI", str) || o.b("com.tencent.mm.plugin.finder.ui.FinderShareFeedRelUI", str);
    }

    public static final boolean d(String str) {
        List<ActivityManager.AppTask> appTasks;
        String className;
        String className2;
        Context applicationContext;
        if (o.b("com.tencent.mm.plugin.finder.ui.FinderMultiTaskRouterUI", str) || o.b("FinderMultiTaskRouterUI", str)) {
            return false;
        }
        if (a(str)) {
            return true;
        }
        if (com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.f94238a.l()) {
            ((xw2.j) ((zw2.e) n0.c(zw2.e.class))).getClass();
            return ax2.m.f10256a.s();
        }
        try {
            Context context = a3.f181960a;
            Object systemService = (context == null || (applicationContext = context.getApplicationContext()) == null) ? null : applicationContext.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            if (activityManager != null && (appTasks = activityManager.getAppTasks()) != null) {
                Iterator<T> it = appTasks.iterator();
                while (it.hasNext()) {
                    ActivityManager.RecentTaskInfo taskInfo = ((ActivityManager.AppTask) it.next()).getTaskInfo();
                    if (taskInfo != null) {
                        ComponentName componentName = taskInfo.topActivity;
                        String str2 = "";
                        if (componentName == null || (className = componentName.getClassName()) == null) {
                            className = "";
                        }
                        ComponentName componentName2 = taskInfo.baseActivity;
                        if (componentName2 != null && (className2 = componentName2.getClassName()) != null) {
                            str2 = className2;
                        }
                        if (o.b(className, str) || o.b(fx1.b.h(className), str)) {
                            m2.j("MicroMsg.FinderMultiReport", "baseActivity = " + str2 + ", topActivity = " + className + ", activityName = " + str, null);
                            return a(str2);
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static final boolean e(String str) {
        List<ActivityManager.AppTask> appTasks;
        String className;
        String className2;
        Context applicationContext;
        try {
            Context context = a3.f181960a;
            Object systemService = (context == null || (applicationContext = context.getApplicationContext()) == null) ? null : applicationContext.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            if (activityManager == null || (appTasks = activityManager.getAppTasks()) == null) {
                return false;
            }
            Iterator<T> it = appTasks.iterator();
            while (it.hasNext()) {
                ActivityManager.RecentTaskInfo taskInfo = ((ActivityManager.AppTask) it.next()).getTaskInfo();
                if (taskInfo != null) {
                    ComponentName componentName = taskInfo.topActivity;
                    String str2 = "";
                    if (componentName == null || (className = componentName.getClassName()) == null) {
                        className = "";
                    }
                    ComponentName componentName2 = taskInfo.baseActivity;
                    if (componentName2 != null && (className2 = componentName2.getClassName()) != null) {
                        str2 = className2;
                    }
                    if (o.b(className, str) || o.b(fx1.b.h(className), str)) {
                        m2.j("MicroMsg.FinderMultiReport", "baseActivity = " + str2 + ", topActivity = " + className + ", activityName = " + str, null);
                        return b(str2);
                    }
                }
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }
}
