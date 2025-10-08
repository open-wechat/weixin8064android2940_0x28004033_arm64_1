package com.tencent.mm.plugin.appbrand.platform.window.activity;

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import com.tencent.mm.plugin.appbrand.utils.e4;
import com.tencent.mm.plugin.appbrand.utils.g4;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public final class e0 {

    /* renamed from: g, reason: collision with root package name */
    public static final SparseArray f82483g = new SparseArray();

    /* renamed from: h, reason: collision with root package name */
    public static final AtomicBoolean f82484h = new AtomicBoolean(false);

    /* renamed from: a, reason: collision with root package name */
    public final String f82485a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f82486b;

    /* renamed from: c, reason: collision with root package name */
    public e4 f82487c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f82488d;

    /* renamed from: e, reason: collision with root package name */
    public g4 f82489e;

    /* renamed from: f, reason: collision with root package name */
    public final List f82490f;

    public e0(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f82485a = "MicroMsg.AppBrand.AppBrandOrientationObservable#" + hashCode();
        this.f82486b = activity.getApplicationContext();
        this.f82487c = e4.NONE;
        this.f82488d = new Object();
        this.f82490f = new CopyOnWriteArrayList();
    }

    public static final e0 b(Activity activity) {
        e0 e0Var;
        kotlin.jvm.internal.o.g(activity, "activity");
        if (!f82484h.getAndSet(true)) {
            activity.getApplication().registerActivityLifecycleCallbacks(new c0());
        }
        int iHashCode = activity.hashCode();
        SparseArray sparseArray = f82483g;
        synchronized (sparseArray) {
            e0Var = (e0) sparseArray.get(iHashCode);
            if (e0Var == null) {
                e0Var = new e0(activity);
                sparseArray.put(iHashCode, e0Var);
            }
        }
        return e0Var;
    }

    public final void a(boolean z16) {
        g4 g4Var;
        synchronized (this.f82488d) {
            if (z16) {
                if (this.f82489e == null) {
                    this.f82489e = new g4(this.f82486b, new d0(this));
                }
                g4Var = this.f82489e;
                kotlin.jvm.internal.o.d(g4Var);
            } else {
                g4Var = this.f82489e;
            }
            if (g4Var != null) {
                g4Var.enable();
            }
        }
    }
}
