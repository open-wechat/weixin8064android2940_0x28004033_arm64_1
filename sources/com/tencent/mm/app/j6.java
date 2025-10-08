package com.tencent.mm.app;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* loaded from: classes15.dex */
public class j6 implements Application.ActivityLifecycleCallbacks {
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(final Activity activity, final Bundle bundle) {
        zq.g.b(h6.class, new zq.o() { // from class: com.tencent.mm.app.j6$$a
            @Override // zq.o
            public final boolean a(zq.n nVar) {
                ((h6) nVar).onActivityCreated(activity, bundle);
                return false;
            }
        });
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(final Activity activity) {
        zq.g.b(h6.class, new zq.o() { // from class: com.tencent.mm.app.j6$$e
            @Override // zq.o
            public final boolean a(zq.n nVar) {
                ((h6) nVar).onActivityDestroyed(activity);
                return false;
            }
        });
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(final Activity activity) {
        zq.g.b(h6.class, new zq.o() { // from class: com.tencent.mm.app.j6$$b
            @Override // zq.o
            public final boolean a(zq.n nVar) {
                ((h6) nVar).onActivityPaused(activity);
                return false;
            }
        });
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostCreated(Activity activity, Bundle bundle) {
        for (zq.q qVar : ((zq.c) zq.g.f(h6.class)).all()) {
            if (zq.g.d(zq.g.f446839c, qVar)) {
                ((h6) ((zq.n) qVar.get())).onActivityPostCreated(activity, bundle);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostDestroyed(Activity activity) {
        for (zq.q qVar : ((zq.c) zq.g.f(h6.class)).all()) {
            if (zq.g.d(zq.g.f446839c, qVar)) {
                ((h6) ((zq.n) qVar.get())).onActivityPostDestroyed(activity);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostPaused(Activity activity) {
        for (zq.q qVar : ((zq.c) zq.g.f(h6.class)).all()) {
            if (zq.g.d(zq.g.f446839c, qVar)) {
                ((h6) ((zq.n) qVar.get())).onActivityPostPaused(activity);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostResumed(Activity activity) {
        for (zq.q qVar : ((zq.c) zq.g.f(h6.class)).all()) {
            if (zq.g.d(zq.g.f446839c, qVar)) {
                ((h6) ((zq.n) qVar.get())).onActivityPostResumed(activity);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostSaveInstanceState(Activity activity, Bundle bundle) {
        for (zq.q qVar : ((zq.c) zq.g.f(h6.class)).all()) {
            if (zq.g.d(zq.g.f446839c, qVar)) {
                ((h6) ((zq.n) qVar.get())).onActivityPostSaveInstanceState(activity, bundle);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostStarted(Activity activity) {
        for (zq.q qVar : ((zq.c) zq.g.f(h6.class)).all()) {
            if (zq.g.d(zq.g.f446839c, qVar)) {
                ((h6) ((zq.n) qVar.get())).onActivityPostStarted(activity);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostStopped(Activity activity) {
        for (zq.q qVar : ((zq.c) zq.g.f(h6.class)).all()) {
            if (zq.g.d(zq.g.f446839c, qVar)) {
                ((h6) ((zq.n) qVar.get())).onActivityPostStopped(activity);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        for (zq.q qVar : ((zq.c) zq.g.f(h6.class)).all()) {
            if (zq.g.d(zq.g.f446839c, qVar)) {
                ((h6) ((zq.n) qVar.get())).onActivityPreCreated(activity, bundle);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreDestroyed(Activity activity) {
        for (zq.q qVar : ((zq.c) zq.g.f(h6.class)).all()) {
            if (zq.g.d(zq.g.f446839c, qVar)) {
                ((h6) ((zq.n) qVar.get())).onActivityPreDestroyed(activity);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPrePaused(Activity activity) {
        for (zq.q qVar : ((zq.c) zq.g.f(h6.class)).all()) {
            if (zq.g.d(zq.g.f446839c, qVar)) {
                ((h6) ((zq.n) qVar.get())).onActivityPrePaused(activity);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreResumed(Activity activity) {
        for (zq.q qVar : ((zq.c) zq.g.f(h6.class)).all()) {
            if (zq.g.d(zq.g.f446839c, qVar)) {
                ((h6) ((zq.n) qVar.get())).onActivityPreResumed(activity);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreSaveInstanceState(Activity activity, Bundle bundle) {
        for (zq.q qVar : ((zq.c) zq.g.f(h6.class)).all()) {
            if (zq.g.d(zq.g.f446839c, qVar)) {
                ((h6) ((zq.n) qVar.get())).onActivityPreSaveInstanceState(activity, bundle);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreStarted(Activity activity) {
        for (zq.q qVar : ((zq.c) zq.g.f(h6.class)).all()) {
            if (zq.g.d(zq.g.f446839c, qVar)) {
                ((h6) ((zq.n) qVar.get())).onActivityPreStarted(activity);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreStopped(Activity activity) {
        for (zq.q qVar : ((zq.c) zq.g.f(h6.class)).all()) {
            if (zq.g.d(zq.g.f446839c, qVar)) {
                ((h6) ((zq.n) qVar.get())).onActivityPreStopped(activity);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(final Activity activity) {
        zq.g.b(h6.class, new zq.o() { // from class: com.tencent.mm.app.j6$$f
            @Override // zq.o
            public final boolean a(zq.n nVar) {
                ((h6) nVar).onActivityResumed(activity);
                return false;
            }
        });
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        for (zq.q qVar : ((zq.c) zq.g.f(h6.class)).all()) {
            if (zq.g.d(zq.g.f446839c, qVar)) {
                ((h6) ((zq.n) qVar.get())).onActivitySaveInstanceState(activity, bundle);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(final Activity activity) {
        zq.g.b(h6.class, new zq.o() { // from class: com.tencent.mm.app.j6$$d
            @Override // zq.o
            public final boolean a(zq.n nVar) {
                ((h6) nVar).onActivityStarted(activity);
                return false;
            }
        });
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(final Activity activity) {
        zq.g.b(h6.class, new zq.o() { // from class: com.tencent.mm.app.j6$$c
            @Override // zq.o
            public final boolean a(zq.n nVar) {
                ((h6) nVar).onActivityStopped(activity);
                return false;
            }
        });
    }
}
