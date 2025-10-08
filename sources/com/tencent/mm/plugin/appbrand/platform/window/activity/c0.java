package com.tencent.mm.plugin.appbrand.platform.window.activity;

import android.app.Activity;
import android.util.SparseArray;

/* loaded from: classes8.dex */
public final class c0 extends zc1.a {
    @Override // zc1.a, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        int iHashCode = activity.hashCode();
        SparseArray sparseArray = e0.f82483g;
        synchronized (sparseArray) {
            sparseArray.remove(iHashCode);
        }
    }
}
