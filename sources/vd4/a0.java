package vd4;

import android.graphics.SurfaceTexture;

/* loaded from: classes13.dex */
public final class a0 implements SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f380974d;

    public a0(c0 c0Var) {
        this.f380974d = c0Var;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        c0 c0Var = this.f380974d;
        c0.a(c0Var);
        c0Var.f380990h = true;
    }
}
