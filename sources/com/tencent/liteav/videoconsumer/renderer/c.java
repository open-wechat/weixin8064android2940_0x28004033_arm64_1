package com.tencent.liteav.videoconsumer.renderer;

/* loaded from: classes13.dex */
final /* synthetic */ class c implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final a f28474a;

    private c(a aVar) {
        this.f28474a = aVar;
    }

    public static Runnable a(a aVar) {
        return new c(aVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.b(this.f28474a);
    }
}
