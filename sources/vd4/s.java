package vd4;

import android.graphics.SurfaceTexture;

/* loaded from: classes13.dex */
public final class s implements SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f381123d;

    public s(c0 c0Var) {
        this.f381123d = c0Var;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        c0.a(this.f381123d);
    }
}
