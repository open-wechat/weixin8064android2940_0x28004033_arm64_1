package fk2;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import nt0.kc;

/* loaded from: classes9.dex */
public final class k5 implements Application.ActivityLifecycleCallbacks {
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        kotlin.jvm.internal.o.g(activity, "activity");
        if (l5.f230462b.length() > 0) {
            String localClassName = activity.getLocalClassName();
            kotlin.jvm.internal.o.f(localClassName, "getLocalClassName(...)");
            if (wk5.n0.y(localClassName, l5.f230462b, false)) {
                long jC = kc.c();
                if (jC - l5.f230461a > 120000) {
                    return;
                }
                h5 h5Var = new h5(l5.f230462b);
                h5Var.f230356b = l5.f230461a;
                h5Var.f230357c = jC;
                l5.f230464d = h5Var;
                l5.f230461a = 0L;
                l5.f230462b = "";
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        h5 h5Var = l5.f230464d;
        if (h5Var != null) {
            String localClassName = activity.getLocalClassName();
            kotlin.jvm.internal.o.f(localClassName, "getLocalClassName(...)");
            boolean z16 = false;
            if (wk5.n0.y(localClassName, h5Var.f230355a, false) && h5Var.f230359e == 0) {
                z16 = true;
            }
            if (!z16) {
                h5Var = null;
            }
            if (h5Var != null) {
                h5Var.f230359e = kc.c();
                activity.getWindow().getDecorView().post(j5.f230389d);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(outState, "outState");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onActivityStarted(android.app.Activity r9) {
        /*
            r8 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.o.g(r9, r0)
            fk2.h5 r0 = fk2.l5.f230464d
            r1 = 0
            if (r0 == 0) goto L28
            java.lang.String r9 = r9.getLocalClassName()
            java.lang.String r2 = "getLocalClassName(...)"
            kotlin.jvm.internal.o.f(r9, r2)
            java.lang.String r2 = r0.f230355a
            r3 = 0
            boolean r9 = wk5.n0.y(r9, r2, r3)
            if (r9 == 0) goto L25
            long r4 = r0.f230358d
            r6 = 0
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 != 0) goto L25
            r3 = 1
        L25:
            if (r3 == 0) goto L28
            goto L29
        L28:
            r0 = r1
        L29:
            if (r0 != 0) goto L2c
            goto L32
        L2c:
            long r1 = nt0.kc.c()
            r0.f230358d = r1
        L32:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: fk2.k5.onActivityStarted(android.app.Activity):void");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
    }
}
