package vd4;

import android.graphics.SurfaceTexture;

/* loaded from: classes13.dex */
public final class f0 implements SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f381014d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ lm0.c f381015e;

    public f0(n0 n0Var, lm0.c cVar) {
        this.f381014d = n0Var;
        this.f381015e = cVar;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        lm0.c cVar = this.f381015e;
        n0 n0Var = this.f381014d;
        n0Var.d(new e0(surfaceTexture, n0Var, cVar));
    }
}
