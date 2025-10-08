package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Context;

/* loaded from: classes8.dex */
public interface l {
    uc.b B(Class cls);

    void a(int i16, String str);

    f0 b(Class cls);

    boolean c(String str, com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var);

    void d(String str, String str2, int[] iArr);

    void e(String str, String str2, int i16);

    void g(String str, String str2);

    String getAppId();

    r11.b getAppState();

    default xd5.a getAsyncHandler() {
        return null;
    }

    int getComponentId();

    /* renamed from: getContext */
    Context getF139119d();

    wd1.g2 getDialogContainer();

    com.tencent.mm.plugin.appbrand.appstorage.t1 getFileSystem();

    k getInterceptor();

    default re getInvokeCostManager() {
        return null;
    }

    /* renamed from: getJsRuntime */
    com.tencent.mm.plugin.appbrand.jsruntime.t getF139120e();

    default androidx.lifecycle.y getLifecycleOwner() {
        return null;
    }

    boolean isRunning();

    void j(m5 m5Var, int[] iArr);

    void k(Runnable runnable, long j16);

    g0 m(Class cls);

    boolean o(g0 g0Var);

    void p(Runnable runnable);

    default Context s() {
        return getF139119d();
    }

    default j0 t(String str) {
        return null;
    }

    default void u(Runnable runnable) {
        ((rd5.t0) rd5.t0.f344539d).g(runnable);
    }

    void w(m5 m5Var);
}
