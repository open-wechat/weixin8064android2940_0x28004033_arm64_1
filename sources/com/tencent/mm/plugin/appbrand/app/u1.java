package com.tencent.mm.plugin.appbrand.app;

import android.app.ActivityManager;

/* loaded from: classes8.dex */
public final class u1 implements s1 {

    /* renamed from: b, reason: collision with root package name */
    public static final u1 f70943b = new u1();

    @Override // com.tencent.mm.plugin.appbrand.app.s1
    public boolean a(ActivityManager.AppTask appTask) {
        kotlin.jvm.internal.o.g(appTask, "appTask");
        ActivityManager.RecentTaskInfo taskInfo = appTask.getTaskInfo();
        return (taskInfo == null || taskInfo.isRunning) ? false : true;
    }
}
