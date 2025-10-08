package com.tencent.mm.plugin.appbrand.app;

import android.app.ActivityManager;

/* loaded from: classes8.dex */
public final class v1 implements s1 {

    /* renamed from: b, reason: collision with root package name */
    public static final v1 f70960b = new v1();

    @Override // com.tencent.mm.plugin.appbrand.app.s1
    public boolean a(ActivityManager.AppTask appTask) {
        kotlin.jvm.internal.o.g(appTask, "appTask");
        ActivityManager.RecentTaskInfo taskInfo = appTask.getTaskInfo();
        return taskInfo != null && taskInfo.id == -1;
    }
}
