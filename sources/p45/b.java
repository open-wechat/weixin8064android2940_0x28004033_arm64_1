package p45;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class b implements a {

    /* renamed from: d, reason: collision with root package name */
    public static final b f324399d = new b();

    /* renamed from: e, reason: collision with root package name */
    public static final ArrayList f324400e = new ArrayList();

    @Override // p45.a
    public void N2(Object caller, Intent intent) {
        o.g(caller, "caller");
        Application.ActivityLifecycleCallbacks[] activityLifecycleCallbacksArrA = a();
        if (activityLifecycleCallbacksArrA != null) {
            for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : activityLifecycleCallbacksArrA) {
                boolean z16 = activityLifecycleCallbacks instanceof a;
                if (z16) {
                    a aVar = z16 ? (a) activityLifecycleCallbacks : null;
                    if (aVar != null) {
                        aVar.N2(caller, intent);
                    }
                }
            }
        }
    }

    public final Application.ActivityLifecycleCallbacks[] a() {
        Object[] array;
        ArrayList arrayList = f324400e;
        synchronized (arrayList) {
            array = arrayList.size() > 0 ? arrayList.toArray(new Application.ActivityLifecycleCallbacks[0]) : null;
        }
        return (Application.ActivityLifecycleCallbacks[]) array;
    }

    public final boolean b() {
        return Build.VERSION.SDK_INT < 29;
    }

    public final void c(Application.ActivityLifecycleCallbacks callback) {
        o.g(callback, "callback");
        ArrayList arrayList = f324400e;
        synchronized (arrayList) {
            arrayList.add(callback);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        o.g(activity, "activity");
        activity.toString();
        Objects.toString(bundle);
        Application.ActivityLifecycleCallbacks[] activityLifecycleCallbacksArrA = a();
        if (activityLifecycleCallbacksArrA != null) {
            for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : activityLifecycleCallbacksArrA) {
                if (!(activityLifecycleCallbacks instanceof Application.ActivityLifecycleCallbacks)) {
                    activityLifecycleCallbacks = null;
                }
                if (activityLifecycleCallbacks != null) {
                    activityLifecycleCallbacks.onActivityCreated(activity, bundle);
                }
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        o.g(activity, "activity");
        activity.toString();
        Application.ActivityLifecycleCallbacks[] activityLifecycleCallbacksArrA = a();
        if (activityLifecycleCallbacksArrA != null) {
            for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : activityLifecycleCallbacksArrA) {
                if (!(activityLifecycleCallbacks instanceof Application.ActivityLifecycleCallbacks)) {
                    activityLifecycleCallbacks = null;
                }
                if (activityLifecycleCallbacks != null) {
                    activityLifecycleCallbacks.onActivityDestroyed(activity);
                }
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        o.g(activity, "activity");
        activity.toString();
        Application.ActivityLifecycleCallbacks[] activityLifecycleCallbacksArrA = a();
        if (activityLifecycleCallbacksArrA != null) {
            for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : activityLifecycleCallbacksArrA) {
                if (!(activityLifecycleCallbacks instanceof Application.ActivityLifecycleCallbacks)) {
                    activityLifecycleCallbacks = null;
                }
                if (activityLifecycleCallbacks != null) {
                    activityLifecycleCallbacks.onActivityPaused(activity);
                }
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostCreated(Activity activity, Bundle bundle) {
        Application.ActivityLifecycleCallbacks[] activityLifecycleCallbacksArrA;
        o.g(activity, "activity");
        activity.toString();
        Objects.toString(bundle);
        if (b() || (activityLifecycleCallbacksArrA = a()) == null) {
            return;
        }
        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : activityLifecycleCallbacksArrA) {
            if (!(activityLifecycleCallbacks instanceof Application.ActivityLifecycleCallbacks)) {
                activityLifecycleCallbacks = null;
            }
            if (activityLifecycleCallbacks != null) {
                activityLifecycleCallbacks.onActivityPostCreated(activity, bundle);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostDestroyed(Activity activity) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(activity);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/vas/lifecycle/VASLifeCycleMonitor", "com/tencent/mm/ui/vas/lifecycle/VASLifeCycleMonitor", "onActivityPostDestroyed", "(Landroid/app/Activity;)V", this, array);
        o.g(activity, "activity");
        activity.toString();
        if (b()) {
            ie0.a.h(this, "com/tencent/mm/ui/vas/lifecycle/VASLifeCycleMonitor", "com/tencent/mm/ui/vas/lifecycle/VASLifeCycleMonitor", "onActivityPostDestroyed", "(Landroid/app/Activity;)V");
            return;
        }
        Application.ActivityLifecycleCallbacks[] activityLifecycleCallbacksArrA = a();
        if (activityLifecycleCallbacksArrA != null) {
            for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : activityLifecycleCallbacksArrA) {
                if (!(activityLifecycleCallbacks instanceof Application.ActivityLifecycleCallbacks)) {
                    activityLifecycleCallbacks = null;
                }
                if (activityLifecycleCallbacks != null) {
                    activityLifecycleCallbacks.onActivityPostDestroyed(activity);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/vas/lifecycle/VASLifeCycleMonitor", "com/tencent/mm/ui/vas/lifecycle/VASLifeCycleMonitor", "onActivityPostDestroyed", "(Landroid/app/Activity;)V");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostPaused(Activity activity) {
        Application.ActivityLifecycleCallbacks[] activityLifecycleCallbacksArrA;
        o.g(activity, "activity");
        activity.toString();
        if (b() || (activityLifecycleCallbacksArrA = a()) == null) {
            return;
        }
        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : activityLifecycleCallbacksArrA) {
            if (!(activityLifecycleCallbacks instanceof Application.ActivityLifecycleCallbacks)) {
                activityLifecycleCallbacks = null;
            }
            if (activityLifecycleCallbacks != null) {
                activityLifecycleCallbacks.onActivityPostPaused(activity);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostResumed(Activity activity) {
        Application.ActivityLifecycleCallbacks[] activityLifecycleCallbacksArrA;
        o.g(activity, "activity");
        activity.toString();
        if (b() || (activityLifecycleCallbacksArrA = a()) == null) {
            return;
        }
        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : activityLifecycleCallbacksArrA) {
            if (!(activityLifecycleCallbacks instanceof Application.ActivityLifecycleCallbacks)) {
                activityLifecycleCallbacks = null;
            }
            if (activityLifecycleCallbacks != null) {
                activityLifecycleCallbacks.onActivityPostResumed(activity);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostStarted(Activity activity) {
        Application.ActivityLifecycleCallbacks[] activityLifecycleCallbacksArrA;
        o.g(activity, "activity");
        activity.toString();
        if (b() || (activityLifecycleCallbacksArrA = a()) == null) {
            return;
        }
        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : activityLifecycleCallbacksArrA) {
            if (!(activityLifecycleCallbacks instanceof Application.ActivityLifecycleCallbacks)) {
                activityLifecycleCallbacks = null;
            }
            if (activityLifecycleCallbacks != null) {
                activityLifecycleCallbacks.onActivityPostStarted(activity);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostStopped(Activity activity) {
        Application.ActivityLifecycleCallbacks[] activityLifecycleCallbacksArrA;
        o.g(activity, "activity");
        activity.toString();
        if (b() || (activityLifecycleCallbacksArrA = a()) == null) {
            return;
        }
        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : activityLifecycleCallbacksArrA) {
            if (!(activityLifecycleCallbacks instanceof Application.ActivityLifecycleCallbacks)) {
                activityLifecycleCallbacks = null;
            }
            if (activityLifecycleCallbacks != null) {
                activityLifecycleCallbacks.onActivityPostStopped(activity);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(activity);
        arrayList.add(bundle);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/vas/lifecycle/VASLifeCycleMonitor", "com/tencent/mm/ui/vas/lifecycle/VASLifeCycleMonitor", "onActivityPreCreated", "(Landroid/app/Activity;Landroid/os/Bundle;)V", this, array);
        o.g(activity, "activity");
        activity.toString();
        Objects.toString(bundle);
        if (b()) {
            ie0.a.h(this, "com/tencent/mm/ui/vas/lifecycle/VASLifeCycleMonitor", "com/tencent/mm/ui/vas/lifecycle/VASLifeCycleMonitor", "onActivityPreCreated", "(Landroid/app/Activity;Landroid/os/Bundle;)V");
            return;
        }
        Application.ActivityLifecycleCallbacks[] activityLifecycleCallbacksArrA = a();
        if (activityLifecycleCallbacksArrA != null) {
            for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : activityLifecycleCallbacksArrA) {
                if (!(activityLifecycleCallbacks instanceof Application.ActivityLifecycleCallbacks)) {
                    activityLifecycleCallbacks = null;
                }
                if (activityLifecycleCallbacks != null) {
                    activityLifecycleCallbacks.onActivityPreCreated(activity, bundle);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/vas/lifecycle/VASLifeCycleMonitor", "com/tencent/mm/ui/vas/lifecycle/VASLifeCycleMonitor", "onActivityPreCreated", "(Landroid/app/Activity;Landroid/os/Bundle;)V");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreDestroyed(Activity activity) {
        Application.ActivityLifecycleCallbacks[] activityLifecycleCallbacksArrA;
        o.g(activity, "activity");
        activity.toString();
        if (b() || (activityLifecycleCallbacksArrA = a()) == null) {
            return;
        }
        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : activityLifecycleCallbacksArrA) {
            if (!(activityLifecycleCallbacks instanceof Application.ActivityLifecycleCallbacks)) {
                activityLifecycleCallbacks = null;
            }
            if (activityLifecycleCallbacks != null) {
                activityLifecycleCallbacks.onActivityPreDestroyed(activity);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPrePaused(Activity activity) {
        Application.ActivityLifecycleCallbacks[] activityLifecycleCallbacksArrA;
        o.g(activity, "activity");
        activity.toString();
        if (b() || (activityLifecycleCallbacksArrA = a()) == null) {
            return;
        }
        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : activityLifecycleCallbacksArrA) {
            if (!(activityLifecycleCallbacks instanceof Application.ActivityLifecycleCallbacks)) {
                activityLifecycleCallbacks = null;
            }
            if (activityLifecycleCallbacks != null) {
                activityLifecycleCallbacks.onActivityPrePaused(activity);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreResumed(Activity activity) {
        Application.ActivityLifecycleCallbacks[] activityLifecycleCallbacksArrA;
        o.g(activity, "activity");
        activity.toString();
        if (b() || (activityLifecycleCallbacksArrA = a()) == null) {
            return;
        }
        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : activityLifecycleCallbacksArrA) {
            if (!(activityLifecycleCallbacks instanceof Application.ActivityLifecycleCallbacks)) {
                activityLifecycleCallbacks = null;
            }
            if (activityLifecycleCallbacks != null) {
                activityLifecycleCallbacks.onActivityPreResumed(activity);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreStarted(Activity activity) {
        Application.ActivityLifecycleCallbacks[] activityLifecycleCallbacksArrA;
        o.g(activity, "activity");
        activity.toString();
        if (b() || (activityLifecycleCallbacksArrA = a()) == null) {
            return;
        }
        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : activityLifecycleCallbacksArrA) {
            if (!(activityLifecycleCallbacks instanceof Application.ActivityLifecycleCallbacks)) {
                activityLifecycleCallbacks = null;
            }
            if (activityLifecycleCallbacks != null) {
                activityLifecycleCallbacks.onActivityPreStarted(activity);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreStopped(Activity activity) {
        Application.ActivityLifecycleCallbacks[] activityLifecycleCallbacksArrA;
        o.g(activity, "activity");
        activity.toString();
        if (b() || (activityLifecycleCallbacksArrA = a()) == null) {
            return;
        }
        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : activityLifecycleCallbacksArrA) {
            if (!(activityLifecycleCallbacks instanceof Application.ActivityLifecycleCallbacks)) {
                activityLifecycleCallbacks = null;
            }
            if (activityLifecycleCallbacks != null) {
                activityLifecycleCallbacks.onActivityPreStopped(activity);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        o.g(activity, "activity");
        activity.toString();
        Application.ActivityLifecycleCallbacks[] activityLifecycleCallbacksArrA = a();
        if (activityLifecycleCallbacksArrA != null) {
            for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : activityLifecycleCallbacksArrA) {
                if (!(activityLifecycleCallbacks instanceof Application.ActivityLifecycleCallbacks)) {
                    activityLifecycleCallbacks = null;
                }
                if (activityLifecycleCallbacks != null) {
                    activityLifecycleCallbacks.onActivityResumed(activity);
                }
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        o.g(activity, "activity");
        o.g(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        o.g(activity, "activity");
        activity.toString();
        Application.ActivityLifecycleCallbacks[] activityLifecycleCallbacksArrA = a();
        if (activityLifecycleCallbacksArrA != null) {
            for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : activityLifecycleCallbacksArrA) {
                if (!(activityLifecycleCallbacks instanceof Application.ActivityLifecycleCallbacks)) {
                    activityLifecycleCallbacks = null;
                }
                if (activityLifecycleCallbacks != null) {
                    activityLifecycleCallbacks.onActivityStarted(activity);
                }
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        o.g(activity, "activity");
        activity.toString();
        Application.ActivityLifecycleCallbacks[] activityLifecycleCallbacksArrA = a();
        if (activityLifecycleCallbacksArrA != null) {
            for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : activityLifecycleCallbacksArrA) {
                if (!(activityLifecycleCallbacks instanceof Application.ActivityLifecycleCallbacks)) {
                    activityLifecycleCallbacks = null;
                }
                if (activityLifecycleCallbacks != null) {
                    activityLifecycleCallbacks.onActivityStopped(activity);
                }
            }
        }
    }

    @Override // p45.a
    public void u6(Activity caller) {
        o.g(caller, "caller");
        Application.ActivityLifecycleCallbacks[] activityLifecycleCallbacksArrA = a();
        if (activityLifecycleCallbacksArrA != null) {
            for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : activityLifecycleCallbacksArrA) {
                boolean z16 = activityLifecycleCallbacks instanceof a;
                if (z16) {
                    a aVar = z16 ? (a) activityLifecycleCallbacks : null;
                    if (aVar != null) {
                        aVar.u6(caller);
                    }
                }
            }
        }
    }

    @Override // p45.a
    public void x(Activity caller) {
        o.g(caller, "caller");
        Application.ActivityLifecycleCallbacks[] activityLifecycleCallbacksArrA = a();
        if (activityLifecycleCallbacksArrA != null) {
            for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : activityLifecycleCallbacksArrA) {
                boolean z16 = activityLifecycleCallbacks instanceof a;
                if (z16) {
                    a aVar = z16 ? (a) activityLifecycleCallbacks : null;
                    if (aVar != null) {
                        aVar.x(caller);
                    }
                }
            }
        }
    }
}
