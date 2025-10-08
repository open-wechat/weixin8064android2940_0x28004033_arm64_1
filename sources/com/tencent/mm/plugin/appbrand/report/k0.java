package com.tencent.mm.plugin.appbrand.report;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public final class k0 implements Application.ActivityLifecycleCallbacks {

    /* renamed from: e */
    public static boolean f82816e;

    /* renamed from: d */
    public static final k0 f82815d = new k0();

    /* renamed from: f */
    public static final Map f82817f = new LinkedHashMap();

    public final AppBrandLauncherDesktopReporter a(FragmentActivity activity) {
        AppBrandLauncherDesktopReporter appBrandLauncherDesktopReporter;
        kotlin.jvm.internal.o.g(activity, "activity");
        Map map = f82817f;
        synchronized (map) {
            if (!f82816e) {
                activity.getApplication().registerActivityLifecycleCallbacks(this);
                f82816e = true;
            }
            appBrandLauncherDesktopReporter = (AppBrandLauncherDesktopReporter) ((LinkedHashMap) map).get(activity);
            if (appBrandLauncherDesktopReporter == null) {
                appBrandLauncherDesktopReporter = new AppBrandLauncherDesktopReporter();
                map.put(activity, appBrandLauncherDesktopReporter);
            }
        }
        return appBrandLauncherDesktopReporter;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        Map map = f82817f;
        synchronized (map) {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
    }
}
