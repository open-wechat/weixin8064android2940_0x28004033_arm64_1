package com.tencent.mm.rfx;

import android.graphics.SurfaceTexture;

/* loaded from: classes14.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SurfaceTexture f181749d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RfxPagView f181750e;

    public e(RfxPagView rfxPagView, SurfaceTexture surfaceTexture) {
        this.f181750e = rfxPagView;
        this.f181749d = surfaceTexture;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f181750e.destroySurface(this.f181749d);
    }
}
