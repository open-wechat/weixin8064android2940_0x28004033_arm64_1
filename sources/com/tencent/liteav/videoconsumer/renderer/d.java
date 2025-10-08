package com.tencent.liteav.videoconsumer.renderer;

/* loaded from: classes13.dex */
final /* synthetic */ class d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final a f28475a;

    private d(a aVar) {
        this.f28475a = aVar;
    }

    public static Runnable a(a aVar) {
        return new d(aVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.a(this.f28475a);
    }
}
