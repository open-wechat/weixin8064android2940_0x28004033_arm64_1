package com.tencent.liteav.videobase.utils;

import android.graphics.SurfaceTexture;

/* loaded from: classes13.dex */
final /* synthetic */ class f implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final SurfaceTextureHolder f28354a;

    /* renamed from: b, reason: collision with root package name */
    private final SurfaceTexture f28355b;

    private f(SurfaceTextureHolder surfaceTextureHolder, SurfaceTexture surfaceTexture) {
        this.f28354a = surfaceTextureHolder;
        this.f28355b = surfaceTexture;
    }

    public static Runnable a(SurfaceTextureHolder surfaceTextureHolder, SurfaceTexture surfaceTexture) {
        return new f(surfaceTextureHolder, surfaceTexture);
    }

    @Override // java.lang.Runnable
    public final void run() {
        SurfaceTextureHolder.lambda$onFrameAvailable$0(this.f28354a, this.f28355b);
    }
}
