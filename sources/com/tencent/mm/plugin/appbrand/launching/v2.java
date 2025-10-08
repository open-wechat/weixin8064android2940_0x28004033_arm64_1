package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Future;
import tq4.lf;

/* loaded from: classes8.dex */
public final class v2 implements Callable, de5.d {

    /* renamed from: h, reason: collision with root package name */
    public static final u2 f80380h = new u2(null);

    /* renamed from: i, reason: collision with root package name */
    public static final Map f80381i = new ConcurrentHashMap();

    /* renamed from: d, reason: collision with root package name */
    public final String f80382d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f80383e;

    /* renamed from: f, reason: collision with root package name */
    public final AppBrandSysConfigWC f80384f;

    /* renamed from: g, reason: collision with root package name */
    public Future f80385g;

    public v2(String str, boolean z16, AppBrandSysConfigWC appBrandSysConfigWC, kotlin.jvm.internal.i iVar) {
        this.f80382d = str;
        this.f80383e = z16;
        this.f80384f = appBrandSysConfigWC;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        try {
            nt0.s7[] s7VarArrG = x2.g(this.f80383e, this.f80384f);
            kotlin.jvm.internal.o.f(s7VarArrG, "getAppBrandDataTransfer(...)");
            for (nt0.s7 s7Var : s7VarArrG) {
                if (s7Var.b(lf.f366626g)) {
                    s7Var.c(lf.f366626g);
                }
            }
            Boolean bool = Boolean.TRUE;
            Map map = f80381i;
            if (map instanceof ConcurrentHashMap) {
                String str = this.f80382d;
                Future future = this.f80385g;
                if (future == null) {
                    kotlin.jvm.internal.o.o("attachedFuture");
                    throw null;
                }
                ((ConcurrentHashMap) map).remove(str, future);
            } else {
                synchronized (map) {
                    Object obj = ((ConcurrentHashMap) map).get(this.f80382d);
                    Future future2 = this.f80385g;
                    if (future2 == null) {
                        kotlin.jvm.internal.o.o("attachedFuture");
                        throw null;
                    }
                    if (kotlin.jvm.internal.o.b(obj, future2)) {
                        ((ConcurrentHashMap) map).remove(this.f80382d);
                    }
                }
            }
            return bool;
        } catch (Throwable th6) {
            Map map2 = f80381i;
            if (map2 instanceof ConcurrentHashMap) {
                String str2 = this.f80382d;
                Future future3 = this.f80385g;
                if (future3 == null) {
                    kotlin.jvm.internal.o.o("attachedFuture");
                    throw null;
                }
                ((ConcurrentHashMap) map2).remove(str2, future3);
            } else {
                synchronized (map2) {
                    Object obj2 = ((ConcurrentHashMap) map2).get(this.f80382d);
                    Future future4 = this.f80385g;
                    if (future4 == null) {
                        kotlin.jvm.internal.o.o("attachedFuture");
                        throw null;
                    }
                    if (kotlin.jvm.internal.o.b(obj2, future4)) {
                        ((ConcurrentHashMap) map2).remove(this.f80382d);
                    }
                }
            }
            throw th6;
        }
    }

    @Override // de5.d
    public void f(Future future) {
        kotlin.jvm.internal.o.e(future, "null cannot be cast to non-null type java.util.concurrent.Future<kotlin.Boolean>");
        this.f80385g = future;
    }
}
