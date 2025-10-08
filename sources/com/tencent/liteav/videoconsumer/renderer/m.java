package com.tencent.liteav.videoconsumer.renderer;

/* loaded from: classes13.dex */
final /* synthetic */ class m implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final j f28513a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f28514b;

    private m(j jVar, boolean z16) {
        this.f28513a = jVar;
        this.f28514b = z16;
    }

    public static Runnable a(j jVar, boolean z16) {
        return new m(jVar, z16);
    }

    @Override // java.lang.Runnable
    public final void run() {
        j.a(this.f28513a, this.f28514b);
    }
}
