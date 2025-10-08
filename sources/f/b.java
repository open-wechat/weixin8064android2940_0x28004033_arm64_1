package f;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.Iterator;
import x.e;
import x.f;

/* loaded from: classes11.dex */
public final class b implements Application.ActivityLifecycleCallbacks {
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        g.b.b("%s.onCreate", activity);
        Iterator it = c.f224743a.iterator();
        while (it.hasNext()) {
            ((a) it.next()).getClass();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        g.b.b("%s.onDestroy", activity);
        Iterator it = c.f224743a.iterator();
        while (it.hasNext()) {
            ((a) it.next()).getClass();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        g.b.b("%s.onPause", activity);
        Iterator it = c.f224743a.iterator();
        while (it.hasNext()) {
            ((a) it.next()).getClass();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        g.b.b("%s.onResume", activity);
        Iterator it = c.f224743a.iterator();
        while (it.hasNext()) {
            ((a) it.next()).getClass();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        g.b.b("%s.onSaveInstanceState", activity);
        Iterator it = c.f224743a.iterator();
        while (it.hasNext()) {
            ((a) it.next()).getClass();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        g.b.b("%s.onStart", activity);
        Iterator it = c.f224743a.iterator();
        while (it.hasNext()) {
            ((a) it.next()).getClass();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        g.b.b("%s.onStop", activity);
        Iterator it = c.f224743a.iterator();
        while (it.hasNext()) {
            ((f) ((a) it.next())).getClass();
            ((ib5.b) ib5.d.f269222b).execute(e.f418620b);
        }
    }
}
