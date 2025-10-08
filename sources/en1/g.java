package en1;

import android.graphics.SurfaceTexture;

/* loaded from: classes13.dex */
public final class g implements SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: d */
    public final /* synthetic */ h f222195d;

    public g(h hVar) {
        this.f222195d = hVar;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f222195d.f222209n = true;
    }
}
