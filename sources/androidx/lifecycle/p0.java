package androidx.lifecycle;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;

/* loaded from: classes11.dex */
public class p0 extends g {
    final /* synthetic */ q0 this$0;

    public p0(q0 q0Var) {
        this.this$0 = q0Var;
    }

    @Override // androidx.lifecycle.g, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (Build.VERSION.SDK_INT < 29) {
            int i16 = t0.f7326e;
            ((t0) activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag")).f7327d = this.this$0.f7323n;
        }
    }

    @Override // androidx.lifecycle.g, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        q0 q0Var = this.this$0;
        int i16 = q0Var.f7317e - 1;
        q0Var.f7317e = i16;
        if (i16 == 0) {
            q0Var.f7320h.postDelayed(q0Var.f7322m, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.registerActivityLifecycleCallbacks(new o0(this));
    }

    @Override // androidx.lifecycle.g, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        q0 q0Var = this.this$0;
        int i16 = q0Var.f7316d - 1;
        q0Var.f7316d = i16;
        if (i16 == 0 && q0Var.f7318f) {
            q0Var.f7321i.f(m.ON_STOP);
            q0Var.f7319g = true;
        }
    }
}
