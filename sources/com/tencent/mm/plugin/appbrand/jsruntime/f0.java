package com.tencent.mm.plugin.appbrand.jsruntime;

/* loaded from: classes8.dex */
public interface f0 extends u {
    void E(int i16);

    default void a() {
    }

    default boolean d() {
        return false;
    }

    String e();

    boolean h();

    void i(boolean z16);

    void j(Runnable runnable, boolean z16);

    void post(Runnable runnable);

    default void v0(Runnable runnable) {
        if (h()) {
            runnable.run();
        } else {
            post(runnable);
        }
    }
}
