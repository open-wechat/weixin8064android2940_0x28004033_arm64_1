package com.tencent.liteav.base.util;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.tencent.liteav.base.ContextUtils;
import com.tencent.liteav.base.Log;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes14.dex */
public final class i implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a, reason: collision with root package name */
    private static final r<Boolean> f27965a = new r<>(j.a());

    /* renamed from: b, reason: collision with root package name */
    private volatile WeakReference<Activity> f27966b;

    /* renamed from: c, reason: collision with root package name */
    private volatile Boolean f27967c;

    /* renamed from: d, reason: collision with root package name */
    private volatile a f27968d;

    /* renamed from: e, reason: collision with root package name */
    private final Set<Integer> f27969e;

    /* renamed from: f, reason: collision with root package name */
    private final Set<Integer> f27970f;

    public interface a {
        void a(boolean z16);
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private static final i f27971a = new i(0);
    }

    public /* synthetic */ i(byte b16) {
        this();
    }

    public static void a(boolean z16) {
        f27965a.a(Boolean.valueOf(z16));
    }

    public final synchronized boolean b() {
        if (this.f27967c == null) {
            this.f27967c = f27965a.a();
        }
        return this.f27967c.booleanValue();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final synchronized void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final synchronized void onActivityDestroyed(Activity activity) {
        Log.i("ProcessLifecycleOwner", "onActivityDestroyed, activity=".concat(String.valueOf(activity)), new Object[0]);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final synchronized void onActivityPaused(Activity activity) {
        this.f27970f.add(Integer.valueOf(activity.hashCode()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final synchronized void onActivityResumed(Activity activity) {
        b(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final synchronized void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final synchronized void onActivityStarted(Activity activity) {
        b(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final synchronized void onActivityStopped(Activity activity) {
        int iHashCode = activity.hashCode();
        boolean z16 = true;
        if (this.f27969e.contains(Integer.valueOf(iHashCode))) {
            this.f27969e.remove(Integer.valueOf(iHashCode));
            if (this.f27969e.size() != 0) {
                z16 = false;
            }
            b(z16);
        } else if (this.f27969e.size() != 0) {
            b(false);
        } else if (this.f27970f.contains(Integer.valueOf(iHashCode))) {
            b(true);
        }
        this.f27970f.remove(Integer.valueOf(iHashCode));
    }

    private i() {
        this.f27966b = null;
        this.f27967c = null;
        this.f27969e = new HashSet();
        this.f27970f = new HashSet();
        Context applicationContext = ContextUtils.getApplicationContext();
        if (applicationContext == null) {
            Log.e("ProcessLifecycleOwner", "ProcessStateOwner init failed. Context is null", new Object[0]);
        } else {
            ((Application) applicationContext.getApplicationContext()).registerActivityLifecycleCallbacks(this);
        }
    }

    public static i a() {
        return b.f27971a;
    }

    public final synchronized void a(Activity activity) {
        if (activity == null) {
            return;
        }
        WeakReference<Activity> weakReference = this.f27966b;
        if ((weakReference != null ? weakReference.get() : null) != null) {
            Log.i("ProcessLifecycleOwner", "activity is exists, don't need activity from user", new Object[0]);
            return;
        }
        this.f27966b = new WeakReference<>(activity);
        Log.i("ProcessLifecycleOwner", "update activity to " + activity + " from user", new Object[0]);
    }

    private synchronized void b(boolean z16) {
        if (this.f27967c == null || this.f27967c.booleanValue() != z16) {
            this.f27967c = Boolean.valueOf(z16);
            f27965a.a(Boolean.valueOf(z16));
            if (this.f27968d != null) {
                this.f27968d.a(this.f27967c.booleanValue());
            }
        }
    }

    private void b(Activity activity) {
        this.f27969e.add(Integer.valueOf(activity.hashCode()));
        this.f27966b = new WeakReference<>(activity);
        b(false);
        Log.i("ProcessLifecycleOwner", "update activity to ".concat(String.valueOf(activity)), new Object[0]);
    }

    public final synchronized void a(a aVar) {
        this.f27968d = aVar;
    }

    private static boolean a(Context context) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
            if (activityManager == null) {
                Log.e("ProcessLifecycleOwner", "activityManager is null.", new Object[0]);
                return false;
            }
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
            if (runningAppProcesses == null) {
                Log.e("ProcessLifecycleOwner", "processInfoList is null.", new Object[0]);
                return false;
            }
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.importance == 100 && context.getPackageName().equals(runningAppProcessInfo.processName)) {
                    return false;
                }
            }
            return true;
        } catch (Exception e16) {
            Log.e("ProcessLifecycleOwner", "Get App background state failed. ".concat(String.valueOf(e16)), new Object[0]);
            return false;
        }
    }
}
