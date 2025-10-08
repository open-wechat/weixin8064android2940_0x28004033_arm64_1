package com.tencent.mm.plugin.appbrand.ui;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public class w6 extends zc1.a {

    /* renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f85072d = new AtomicBoolean(false);

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f85073e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y6 f85074f;

    public w6(y6 y6Var, Context context) {
        this.f85074f = y6Var;
        this.f85073e = context;
    }

    @Override // zc1.a, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (this.f85073e != activity || this.f85072d.getAndSet(true)) {
            return;
        }
        ((Application) this.f85074f.getApplicationContext()).unregisterActivityLifecycleCallbacks(this);
        rd5.u0 u0Var = rd5.t0.f344539d;
        final Context context = this.f85073e;
        Runnable runnable = new Runnable() { // from class: com.tencent.mm.plugin.appbrand.ui.w6$$a
            @Override // java.lang.Runnable
            public final void run() {
                y6 y6Var = this.f85075d.f85074f;
                Context baseContext = y6Var.getBaseContext();
                Context context2 = context;
                if (context2 == baseContext) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimePersistentContextWrapper", "onActivityPostDestroyed auto release ref to %s", context2);
                    super/*android.content.MutableContextWrapper*/.setBaseContext(y6Var.f85119b);
                }
            }
        };
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(runnable, 0L, false);
    }
}
