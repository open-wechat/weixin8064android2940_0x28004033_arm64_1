package com.tencent.mm.plugin.appbrand.ui;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Intent;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class m8 {

    /* renamed from: a, reason: collision with root package name */
    public boolean[] f84634a = null;

    /* renamed from: b, reason: collision with root package name */
    public Intent f84635b = null;

    /* renamed from: c, reason: collision with root package name */
    public AppBrandUI f84636c = null;

    public static boolean b(Intent intent, Activity activity) {
        List<ActivityManager.AppTask> appTasks;
        ActivityManager.RecentTaskInfo taskInfo;
        int iG = com.tencent.mm.sdk.platformtools.c2.g(intent, "key_appbrand_source_android_task_id", 0);
        if (iG == 0) {
            return false;
        }
        Object obj = u3.j.f369215a;
        ActivityManager activityManager = (ActivityManager) u3.f.b(activity, ActivityManager.class);
        if (activityManager != null && (appTasks = activityManager.getAppTasks()) != null) {
            Iterator<ActivityManager.AppTask> it = appTasks.iterator();
            while (it.hasNext()) {
                try {
                    taskInfo = it.next().getTaskInfo();
                } catch (IllegalArgumentException unused) {
                    taskInfo = null;
                }
                if (taskInfo != null && iG == taskInfo.id) {
                    try {
                        Intent intent2 = taskInfo.baseIntent;
                        if (intent2 != null && "android.intent.action.MAIN".equals(intent2.getAction()) && intent2.getCategories() != null && intent2.getCategories().contains("android.intent.category.LAUNCHER")) {
                            return true;
                        }
                        ComponentName componentName = taskInfo.baseActivity;
                        if (componentName != null && ym5.l.b(componentName.getShortClassName(), ".ui.LauncherUI")) {
                            return true;
                        }
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandUIAndroid12CloseAnimationWorkaround", "onActivityNewIntent check taskId:%d is launcherIntent, get unrecognized exception:%s", Integer.valueOf(iG), e16);
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(com.tencent.mm.plugin.appbrand.ui.AppBrandUI r6, com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC r7) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.ui.m8.a(com.tencent.mm.plugin.appbrand.ui.AppBrandUI, com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC):boolean");
    }

    public void c(AppBrandUI appBrandUI, Intent intent) {
        Intent intent2;
        AppBrandUI appBrandUI2;
        try {
            if (intent == null) {
                this.f84634a = new boolean[]{false};
            } else if (com.tencent.mm.sdk.platformtools.c2.g(intent, "key_appbrand_source_android_task_id", 0) != appBrandUI.getTaskId()) {
                this.f84634a = null;
            } else if (this.f84634a == null && (intent2 = this.f84635b) != null && (appBrandUI2 = this.f84636c) != null) {
                this.f84634a = new boolean[]{b(intent2, appBrandUI2)};
            }
        } finally {
            this.f84635b = intent;
            this.f84636c = appBrandUI;
        }
    }
}
