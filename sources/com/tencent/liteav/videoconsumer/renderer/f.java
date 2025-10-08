package com.tencent.liteav.videoconsumer.renderer;

import android.view.SurfaceView;

/* loaded from: classes13.dex */
final /* synthetic */ class f implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final e f28488a;

    /* renamed from: b, reason: collision with root package name */
    private final SurfaceView f28489b;

    private f(e eVar, SurfaceView surfaceView) {
        this.f28488a = eVar;
        this.f28489b = surfaceView;
    }

    public static Runnable a(e eVar, SurfaceView surfaceView) {
        return new f(eVar, surfaceView);
    }

    @Override // java.lang.Runnable
    public final void run() {
        e.a(this.f28488a, this.f28489b);
    }
}
