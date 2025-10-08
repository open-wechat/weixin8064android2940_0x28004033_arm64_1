package com.tencent.mm.plugin.finder.service;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import java.lang.ref.WeakReference;
import java.util.Set;

/* loaded from: classes8.dex */
public final class b3 implements Application.ActivityLifecycleCallbacks {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l3 f118569d;

    public b3(l3 l3Var) {
        this.f118569d = l3Var;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        kotlin.jvm.internal.o.g(activity, "activity");
        if (activity instanceof MMFinderUI) {
            return;
        }
        l3 l3Var = this.f118569d;
        if (l3Var.ga(activity)) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderMultiTaskService", "onActivityCreated: non finder activity = ".concat(activity.getClass().getSimpleName()), null);
            l3Var.f118690w.add(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        l3 l3Var = this.f118569d;
        l3Var.f118689v.remove(activity);
        if (l3Var.f118690w.remove(activity)) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderMultiTaskService", "onActivityDestroyed: non finder activity same task activity = ".concat(activity.getClass().getSimpleName()), null);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f118569d.f118688u = null;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f118569d.f118688u = new WeakReference(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        if (activity instanceof MMFinderUI) {
            return;
        }
        l3 l3Var = this.f118569d;
        if (l3Var.ga(activity)) {
            Set set = l3Var.f118689v;
            if (set.contains(activity)) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderMultiTaskService", "onNonFinderActivityForeground: activity = ".concat(activity.getClass().getSimpleName()), null);
            set.add(activity);
            l3Var.f118683p = 0L;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        if (activity instanceof MMFinderUI) {
            return;
        }
        l3 l3Var = this.f118569d;
        if (l3Var.ga(activity)) {
            Set set = l3Var.f118689v;
            set.remove(activity);
            com.tencent.mm.sdk.platformtools.m2.j("FinderMultiTaskService", "onNonFinderActivityBackground: activity = ".concat(activity.getClass().getSimpleName()), null);
            if (set.size() == 0 && l3Var.f118685r.size() == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderMultiTaskService", "onNonFinderActivityBackground: record finder background timestamp", null);
                l3Var.f118683p = System.currentTimeMillis();
            }
        }
    }
}
