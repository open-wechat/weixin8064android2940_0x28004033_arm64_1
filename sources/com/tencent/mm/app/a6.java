package com.tencent.mm.app;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.SystemClock;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public class a6 implements Application.ActivityLifecycleCallbacks {

    /* renamed from: d */
    public final /* synthetic */ g6 f50646d;

    public a6(g6 g6Var) {
        this.f50646d = g6Var;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        g6 g6Var = this.f50646d;
        g6Var.getClass();
        boolean zA = dv4.b.a(activity);
        synchronized (g6Var.H) {
            int[] iArr = g6Var.H;
            iArr[0] = iArr[0] + 1;
            if (zA) {
                iArr[1] = iArr[1] + 1;
            }
        }
        if (g6Var.c(false) == 1) {
            g6Var.f50808m = SystemClock.elapsedRealtime();
            g6Var.f50802d.removeCallbacks(g6Var.M);
        }
        if (g6Var.c(true) == 1) {
            g6Var.f50809n = SystemClock.elapsedRealtime();
            g6Var.f50811p = g6Var.g(true);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        g6 g6Var = this.f50646d;
        g6Var.getClass();
        boolean zA = dv4.b.a(activity);
        synchronized (g6Var.H) {
            int[] iArr = g6Var.H;
            iArr[0] = iArr[0] - 1;
            if (zA) {
                iArr[1] = iArr[1] - 1;
            }
        }
        if (g6Var.f50815t && g6Var.c(false) == 0) {
            g6Var.f50802d.removeCallbacks(g6Var.M);
            g6Var.f50802d.postDelayed(g6Var.M, TimeUnit.SECONDS.toMillis(2L));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        d6 d6Var;
        g6 g6Var = this.f50646d;
        if (g6Var.c(true) <= 0 || (d6Var = g6Var.G) == null) {
            return;
        }
        d6Var.a();
        g6Var.G = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x00be  */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onActivityResumed(android.app.Activity r13) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.app.a6.onActivityResumed(android.app.Activity):void");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        g6 g6Var = this.f50646d;
        g6Var.getClass();
        boolean zA = dv4.b.a(activity);
        synchronized (g6Var.I) {
            int[] iArr = g6Var.I;
            iArr[0] = iArr[0] + 1;
            if (zA) {
                iArr[1] = iArr[1] + 1;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        int[] iArr;
        int i16;
        g6 g6Var = this.f50646d;
        g6Var.getClass();
        boolean zA = dv4.b.a(activity);
        synchronized (g6Var.I) {
            iArr = g6Var.I;
            iArr[0] = iArr[0] - 1;
            if (zA) {
                iArr[1] = iArr[1] - 1;
            }
        }
        if (g6Var.f50815t) {
            return;
        }
        synchronized (iArr) {
            i16 = g6Var.I[0];
        }
        if (i16 == 0) {
            g6Var.f50802d.removeCallbacks(g6Var.L);
            g6Var.f50802d.postDelayed(g6Var.L, g6.R);
        }
    }
}
