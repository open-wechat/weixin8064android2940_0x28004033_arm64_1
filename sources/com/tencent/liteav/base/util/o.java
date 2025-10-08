package com.tencent.liteav.base.util;

import com.tencent.liteav.base.util.l;

/* loaded from: classes13.dex */
final /* synthetic */ class o implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final l.a f27990a;

    /* renamed from: b, reason: collision with root package name */
    private final Runnable f27991b;

    private o(l.a aVar, Runnable runnable) {
        this.f27990a = aVar;
        this.f27991b = runnable;
    }

    public static Runnable a(l.a aVar, Runnable runnable) {
        return new o(aVar, runnable);
    }

    @Override // java.lang.Runnable
    public final void run() {
        l.a aVar = this.f27990a;
        this.f27991b.run();
        synchronized (l.this) {
            l.this.f27981c.remove(aVar);
        }
    }
}
