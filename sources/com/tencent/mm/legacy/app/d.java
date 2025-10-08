package com.tencent.mm.legacy.app;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class d implements Application.ActivityLifecycleCallbacks {
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        g.f64498e = g.a(activity);
        synchronized (g.class) {
            g.f64497d = false;
            g.b().remove("kLastCallOnStopClientVersion");
        }
        String strA = g.a(activity);
        synchronized (g.class) {
            m2.j("MicroMsg.AccidentallyQuitMonitor", "[+] Calling markOnStartCalled, activity: %s, skip_rest: %s", strA, Boolean.valueOf(g.f64496c));
            if (g.f64496c) {
                return;
            }
            if (g.b().getInt("kLastCallOnStartClientVersion", 0) != com.tencent.mm.sdk.platformtools.z.f182623h) {
                g.b().putInt("kLastCallOnStartClientVersion", com.tencent.mm.sdk.platformtools.z.f182623h);
            }
            g.f64496c = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (TextUtils.equals(g.f64498e, g.a(activity))) {
            String strA = g.a(activity);
            synchronized (g.class) {
                m2.j("MicroMsg.AccidentallyQuitMonitor", "[+] Calling markOnStopCalled, activity: %s, skip_rest: %s", strA, Boolean.valueOf(g.f64497d));
                if (g.f64497d) {
                    return;
                }
                if (g.b().getInt("kLastCallOnStopClientVersion", 0) != com.tencent.mm.sdk.platformtools.z.f182623h) {
                    g.b().putInt("kLastCallOnStopClientVersion", com.tencent.mm.sdk.platformtools.z.f182623h);
                }
                g.f64497d = true;
            }
        }
    }
}
