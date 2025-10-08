package com.tencent.mm.plugin.appbrand.app;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Intent;
import com.tencent.mm.plugin.appbrand.ui.AppBrandPreLoadingUI;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI;
import java.util.Set;

/* loaded from: classes8.dex */
public final class m1 {

    /* renamed from: a, reason: collision with root package name */
    public static final m1 f70834a = new m1();

    public final boolean a(ActivityManager.AppTask appTask) {
        Intent intent;
        ComponentName component;
        kotlin.jvm.internal.o.g(appTask, "appTask");
        ActivityManager.RecentTaskInfo taskInfo = appTask.getTaskInfo();
        if (taskInfo != null && (intent = taskInfo.baseIntent) != null && !kotlin.jvm.internal.o.b(intent.getAction(), "android.intent.action.MAIN")) {
            Set<String> categories = intent.getCategories();
            if ((categories != null && categories.contains("android.intent.category.LAUNCHER")) || (component = intent.getComponent()) == null) {
                return false;
            }
            String className = component.getClassName();
            kotlin.jvm.internal.o.f(className, "getClassName(...)");
            if (wk5.i0.w(className, AppBrandUI.class.getName(), false)) {
                return true;
            }
            if (a2.f70666m) {
                String className2 = component.getClassName();
                kotlin.jvm.internal.o.f(className2, "getClassName(...)");
                if (wk5.i0.w(className2, AppBrandPreLoadingUI.class.getName(), false)) {
                    return true;
                }
            }
        }
        return false;
    }
}
