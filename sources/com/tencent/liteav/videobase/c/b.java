package com.tencent.liteav.videobase.c;

/* loaded from: classes13.dex */
final /* synthetic */ class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final a f28225a;

    private b(a aVar) {
        this.f28225a = aVar;
    }

    public static Runnable a(a aVar) {
        return new b(aVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.a(this.f28225a);
    }
}
