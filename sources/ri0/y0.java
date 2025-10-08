package ri0;

import android.graphics.SurfaceTexture;

/* loaded from: classes13.dex */
public final class y0 implements SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f346286d;

    public y0(z0 z0Var) {
        this.f346286d = z0Var;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        z0 z0Var = this.f346286d;
        z0Var.c(new x0(z0Var));
    }
}
