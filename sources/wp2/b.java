package wp2;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import kotlin.jvm.internal.o;
import wk5.i0;

/* loaded from: classes9.dex */
public final class b implements Application.ActivityLifecycleCallbacks {
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        o.g(activity, "activity");
        String shortClassName = activity.getComponentName().getShortClassName();
        o.f(shortClassName, "getShortClassName(...)");
        if (i0.l(shortClassName, "FinderHomeAffinityUI", false)) {
            c.f394227d = "finder";
            c.f394224a.c("finder");
            return;
        }
        String shortClassName2 = activity.getComponentName().getShortClassName();
        o.f(shortClassName2, "getShortClassName(...)");
        if (i0.l(shortClassName2, "FinderLiveSquareNewEntranceUI", false)) {
            c.f394227d = "live";
            c.f394224a.c("live");
            return;
        }
        String shortClassName3 = activity.getComponentName().getShortClassName();
        o.f(shortClassName3, "getShortClassName(...)");
        if (i0.l(shortClassName3, "SnsTimeLineUI", false)) {
            c.f394227d = "sns";
            c.f394224a.c("sns");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        o.g(activity, "activity");
        String shortClassName = activity.getComponentName().getShortClassName();
        o.f(shortClassName, "getShortClassName(...)");
        if (i0.l(shortClassName, "FinderHomeAffinityUI", false)) {
            c.f394224a.d("finder");
            c.f394227d = "";
            return;
        }
        String shortClassName2 = activity.getComponentName().getShortClassName();
        o.f(shortClassName2, "getShortClassName(...)");
        if (i0.l(shortClassName2, "FinderLiveSquareNewEntranceUI", false)) {
            c.f394224a.d("live");
            c.f394227d = "";
            return;
        }
        String shortClassName3 = activity.getComponentName().getShortClassName();
        o.f(shortClassName3, "getShortClassName(...)");
        if (i0.l(shortClassName3, "SnsTimeLineUI", false)) {
            c.f394224a.d("sns");
            c.f394227d = "";
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        o.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        o.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        o.g(activity, "activity");
        o.g(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        o.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        o.g(activity, "activity");
    }
}
