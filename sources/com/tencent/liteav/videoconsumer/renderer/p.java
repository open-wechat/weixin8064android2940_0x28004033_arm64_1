package com.tencent.liteav.videoconsumer.renderer;

import com.tencent.liteav.videoconsumer.renderer.j;

/* loaded from: classes13.dex */
final /* synthetic */ class p implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final j.AnonymousClass1 f28517a;

    private p(j.AnonymousClass1 anonymousClass1) {
        this.f28517a = anonymousClass1;
    }

    public static Runnable a(j.AnonymousClass1 anonymousClass1) {
        return new p(anonymousClass1);
    }

    @Override // java.lang.Runnable
    public final void run() {
        j.m(j.this);
    }
}
