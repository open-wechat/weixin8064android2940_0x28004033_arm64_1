package com.tencent.mm.plugin.appbrand.ipc;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;

/* loaded from: classes8.dex */
public abstract class e {
    public static final Intent a(Context context) {
        ActivityInfo activityInfo;
        String str;
        List<ActivityManager.RunningTaskInfo> runningTasks;
        ActivityManager.RunningTaskInfo runningTaskInfo;
        kotlin.jvm.internal.o.g(context, "context");
        try {
            Object obj = u3.j.f369215a;
            ActivityManager activityManager = (ActivityManager) u3.f.b(context, ActivityManager.class);
            boolean zY = false;
            ComponentName componentName = (activityManager == null || (runningTasks = activityManager.getRunningTasks(1)) == null || (runningTaskInfo = runningTasks.get(0)) == null) ? null : runningTaskInfo.baseActivity;
            if (componentName == null) {
                return null;
            }
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (activityInfo = packageManager.getActivityInfo(componentName, 128)) != null && (str = activityInfo.taskAffinity) != null) {
                zY = wk5.n0.y(str, ".AppBrandUI", false);
            }
            m2.j("MicroMsg.AppBrand.AppBrandLaunchMMSingleTaskUIHelper", "provideExtrasForSmoothBack, curStackBaseUI: " + componentName + ", curInAppBrandStack: " + zY, null);
            if (!zY) {
                m2.j("MicroMsg.AppBrand.AppBrandLaunchMMSingleTaskUIHelper", "provideExtrasForSmoothBack, not need", null);
                return null;
            }
            m2.j("MicroMsg.AppBrand.AppBrandLaunchMMSingleTaskUIHelper", "provideExtrasForSmoothBack, provide", null);
            Intent intent = new Intent();
            intent.addFlags(268468224);
            return intent;
        } catch (Exception e16) {
            m2.s("MicroMsg.AppBrand.AppBrandLaunchMMSingleTaskUIHelper", "provideExtrasForSmoothBack fail since " + e16, null);
            return null;
        }
    }
}
