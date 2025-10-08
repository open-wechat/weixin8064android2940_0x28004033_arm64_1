package com.tencent.liteav.videoproducer.capture.b;

/* loaded from: classes13.dex */
final /* synthetic */ class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final a f28598a;

    /* renamed from: b, reason: collision with root package name */
    private final int f28599b;

    private b(a aVar, int i16) {
        this.f28598a = aVar;
        this.f28599b = i16;
    }

    public static Runnable a(a aVar, int i16) {
        return new b(aVar, i16);
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.a(this.f28598a, this.f28599b);
    }
}
