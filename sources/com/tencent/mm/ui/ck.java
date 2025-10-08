package com.tencent.mm.ui;

import android.app.Activity;
import android.view.View;
import android.view.WindowInsets;
import java.util.HashSet;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public class ck {

    /* renamed from: b */
    public static final AtomicBoolean f193363b = new AtomicBoolean(false);

    /* renamed from: c */
    public static final WeakHashMap f193364c = new WeakHashMap();

    /* renamed from: a */
    public final Set f193365a = new HashSet();

    public ck(Activity activity) {
        activity.runOnUiThread(new bk(this, activity));
    }

    public static WindowInsets b(Activity activity) {
        return activity.getWindow().getDecorView().getRootWindowInsets();
    }

    public static ck c(Activity activity, boolean z16) {
        ck ckVar;
        WeakHashMap weakHashMap = f193364c;
        synchronized (weakHashMap) {
            ckVar = (ck) weakHashMap.get(activity);
            if (ckVar == null && z16) {
                ckVar = new ck(activity);
                weakHashMap.put(activity, ckVar);
                AtomicBoolean atomicBoolean = f193363b;
                if (!atomicBoolean.get() && activity.getApplication() != null) {
                    activity.getApplication().registerActivityLifecycleCallbacks(new yj(new xj()));
                    atomicBoolean.set(true);
                }
            }
        }
        return ckVar;
    }

    public void a(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        if (onApplyWindowInsetsListener == null) {
            return;
        }
        synchronized (this.f193365a) {
            ((HashSet) this.f193365a).add(onApplyWindowInsetsListener);
        }
    }

    public void d(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        if (onApplyWindowInsetsListener == null) {
            return;
        }
        synchronized (this.f193365a) {
            ((HashSet) this.f193365a).remove(onApplyWindowInsetsListener);
        }
    }
}
