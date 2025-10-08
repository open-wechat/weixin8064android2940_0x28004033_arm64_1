package com.tencent.mm.rfx;

import android.graphics.SurfaceTexture;

/* loaded from: classes14.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SurfaceTexture f181751d;

    public f(RfxPagView rfxPagView, SurfaceTexture surfaceTexture) {
        this.f181751d = surfaceTexture;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f181751d.release();
    }
}
