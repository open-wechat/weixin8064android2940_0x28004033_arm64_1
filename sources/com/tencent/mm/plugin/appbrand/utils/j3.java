package com.tencent.mm.plugin.appbrand.utils;

import android.util.Log;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public final class j3 implements Runnable, c65.a {

    /* renamed from: d, reason: collision with root package name */
    public final n2 f85236d;

    /* renamed from: e, reason: collision with root package name */
    public final Runnable f85237e;

    /* renamed from: f, reason: collision with root package name */
    public final String f85238f;

    /* renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f85239g;

    public j3(n2 mRegistry, Runnable runnable, String str) {
        kotlin.jvm.internal.o.g(mRegistry, "mRegistry");
        this.f85236d = mRegistry;
        this.f85237e = runnable;
        this.f85238f = str;
        this.f85239g = new AtomicBoolean(false);
    }

    public static final j3 a(n2 registry, Runnable runnable) {
        kotlin.jvm.internal.o.g(registry, "registry");
        if (runnable instanceof j3) {
            runnable = ((j3) runnable).f85237e;
        }
        String stackTraceString = Log.getStackTraceString(new Throwable());
        kotlin.jvm.internal.o.f(stackTraceString, "getStackTraceString(...)");
        j3 j3Var = new j3(registry, runnable, stackTraceString);
        registry.keep(j3Var);
        return j3Var;
    }

    @Override // c65.a
    public void dead() {
        this.f85239g.set(true);
    }

    @Override // java.lang.Runnable
    public void run() {
        n2 n2Var = this.f85236d;
        if (this.f85239g.get()) {
            com.tencent.mm.sdk.platformtools.m2.s("Luggage.WXA.LifeCycleWrappedRunnable", "run() but dead, <init> stackTrace = " + this.f85238f, null);
        } else {
            try {
                Runnable runnable = this.f85237e;
                if (runnable != null) {
                    runnable.run();
                }
            } finally {
                n2Var.Z3(this);
            }
        }
    }

    public String toString() {
        return "[LifeCycleWrappedRunnable]" + this.f85237e;
    }
}
