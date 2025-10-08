package nr1;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public abstract class e implements p45.a {
    @Override // p45.a
    public void N2(Object caller, Intent intent) {
        o.g(caller, "caller");
    }

    public abstract void e(Activity activity);

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        o.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        o.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        b bVar;
        o.g(activity, "activity");
        ConcurrentHashMap concurrentHashMap = d.f313416h;
        if (!concurrentHashMap.containsKey(Integer.valueOf(activity.hashCode())) || (bVar = (b) d.f313415g.get(concurrentHashMap.get(Integer.valueOf(activity.hashCode())))) == null) {
            return;
        }
        bVar.f313408i = false;
        Fragment fragment = (Fragment) bVar.f313400a.get();
        if (fragment != null) {
            d.f313412d.s(fragment, false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        o.g(activity, "activity");
        e(activity);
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

    @Override // p45.a
    public void u6(Activity caller) {
        o.g(caller, "caller");
    }

    @Override // p45.a
    public void x(Activity caller) {
        o.g(caller, "caller");
    }
}
