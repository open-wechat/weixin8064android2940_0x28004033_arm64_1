package com.tencent.matrix.lifecycle.owners;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.tencent.matrix.lifecycle.IForegroundStatefulOwner;
import java.util.WeakHashMap;

/* loaded from: classes11.dex */
public final class b0 implements Application.ActivityLifecycleCallbacks {
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        kotlin.jvm.internal.o.g(activity, "activity");
        String str = f0.f34132a;
        WeakHashMap weakHashMap = f0.f34138g;
        boolean zIsEmpty = weakHashMap.isEmpty();
        z zVar = new z(activity);
        synchronized (weakHashMap) {
            zVar.invoke(weakHashMap);
        }
        if (zIsEmpty) {
            IForegroundStatefulOwner iForegroundStatefulOwner = f0.f34144m;
            if (iForegroundStatefulOwner == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.tencent.matrix.lifecycle.owners.ProcessUILifecycleOwner.AsyncOwner");
            }
            ((ProcessUILifecycleOwner$AsyncOwner) iForegroundStatefulOwner).turnOnAsync();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        String str = f0.f34132a;
        WeakHashMap weakHashMap = f0.f34138g;
        a0 a0Var = new a0(activity);
        synchronized (weakHashMap) {
            a0Var.invoke(weakHashMap);
        }
        f0.f34141j.put(activity, f0.f34137f);
        if (f0.f34140i.remove(activity) != null) {
            vi.j.f("Matrix.ProcessLifecycle", "removed [" + activity + "] when destroy, maybe something wrong with onStart/onStop callback", new Object[0]);
        }
        if (f0.f34139h.remove(activity) != null) {
            vi.j.f("Matrix.ProcessLifecycle", "removed [" + activity + "] when destroy, maybe something wrong with onResume/onPause callback", new Object[0]);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        String str = f0.f34132a;
        WeakHashMap weakHashMap = f0.f34139h;
        weakHashMap.remove(activity);
        if (weakHashMap.isEmpty()) {
            f0.f34136e.postDelayed(f0.f34149r, 500L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        String str = f0.f34132a;
        WeakHashMap weakHashMap = f0.f34139h;
        boolean zIsEmpty = weakHashMap.isEmpty();
        weakHashMap.put(activity, f0.f34137f);
        if (zIsEmpty) {
            if (!f0.f34142k) {
                f0.f34136e.removeCallbacks(f0.f34149r);
                return;
            }
            IForegroundStatefulOwner iForegroundStatefulOwner = f0.f34145n;
            if (iForegroundStatefulOwner == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.tencent.matrix.lifecycle.owners.ProcessUILifecycleOwner.AsyncOwner");
            }
            ((ProcessUILifecycleOwner$AsyncOwner) iForegroundStatefulOwner).turnOnAsync();
            f0.f34142k = false;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        String str = f0.f34132a;
        String name = activity.getClass().getName();
        y yVar = f0.f34147p;
        if (yVar != null) {
            try {
                f0.f34136e.post(new e0(yVar, name));
            } catch (Throwable th6) {
                vi.j.d("Matrix.ProcessLifecycle", th6, "", new Object[0]);
            }
        }
        f0.f34148q = name;
        String str2 = f0.f34132a;
        f0.f34153v = activity.getClass().getName();
        WeakHashMap weakHashMap = f0.f34140i;
        boolean zIsEmpty = weakHashMap.isEmpty();
        weakHashMap.put(activity, f0.f34137f);
        if (zIsEmpty && f0.f34143l) {
            IForegroundStatefulOwner iForegroundStatefulOwner = f0.f34146o;
            if (iForegroundStatefulOwner == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.tencent.matrix.lifecycle.owners.ProcessUILifecycleOwner.AsyncOwner");
            }
            ((ProcessUILifecycleOwner$AsyncOwner) iForegroundStatefulOwner).turnOnAsync();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        f0 f0Var = f0.f34155x;
        f0.f34140i.remove(activity);
        f0Var.c();
    }
}
