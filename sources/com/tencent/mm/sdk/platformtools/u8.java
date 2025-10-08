package com.tencent.mm.sdk.platformtools;

import android.app.ActivityManager;
import android.content.Context;
import com.tencent.tinker.loader.hotplug.EnvConsts;

/* loaded from: classes8.dex */
public class u8 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f182542a;

    public u8(Context context) {
        this.f182542a = context;
    }

    public String toString() {
        Context context = this.f182542a;
        if (context == null) {
            return null;
        }
        ActivityManager activityManager = (ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        String packageName = context.getPackageName();
        if (activityManager == null || x8.K0(packageName)) {
            return null;
        }
        StringBuilder sb6 = new StringBuilder();
        try {
            for (ActivityManager.RunningTaskInfo runningTaskInfo : activityManager.getRunningTasks(100)) {
                if (runningTaskInfo.baseActivity.getClassName().startsWith(packageName) || runningTaskInfo.topActivity.getClassName().startsWith(packageName)) {
                    sb6.append(String.format("{id:%d num:%d/%d top:%s base:%s}", Integer.valueOf(runningTaskInfo.id), Integer.valueOf(runningTaskInfo.numRunning), Integer.valueOf(runningTaskInfo.numActivities), runningTaskInfo.topActivity.getShortClassName(), runningTaskInfo.baseActivity.getShortClassName()));
                }
            }
            return sb6.toString();
        } catch (Exception e16) {
            m2.n("MicroMsg.Util", e16, "", new Object[0]);
            return "";
        }
    }
}
