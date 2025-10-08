package com.tencent.mm.app;

/* loaded from: classes.dex */
public final class k3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f50894d;

    public k3(Runnable runnable) {
        this.f50894d = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f50894d.run();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.executeSafely", "execute failed: " + e16.getMessage(), null);
        }
    }
}
