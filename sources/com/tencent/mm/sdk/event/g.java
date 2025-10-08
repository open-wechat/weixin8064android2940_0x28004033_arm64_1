package com.tencent.mm.sdk.event;

/* loaded from: classes8.dex */
public class g extends f65.d {
    @Override // f65.d
    public void a(Runnable runnable) {
        runnable.run();
    }

    @Override // f65.d
    public void b(Runnable runnable, long j16) {
        runnable.run();
    }

    @Override // f65.d
    public void c() {
    }

    @Override // f65.d
    public String d() {
        return Thread.currentThread().toString();
    }
}
