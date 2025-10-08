package na2;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class f implements TextureView.SurfaceTextureListener {

    /* renamed from: d */
    public final /* synthetic */ h f309543d;

    public f(h hVar) {
        this.f309543d = hVar;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surface, int i16, int i17) {
        o.g(surface, "surface");
        TextureView.SurfaceTextureListener surfaceTextureListener = this.f309543d.f309551m;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureAvailable(surface, i16, i17);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        o.g(surface, "surface");
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i16, int i17) {
        o.g(surface, "surface");
        TextureView.SurfaceTextureListener surfaceTextureListener = this.f309543d.f309551m;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureSizeChanged(surface, i16, i17);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        o.g(surface, "surface");
        TextureView.SurfaceTextureListener surfaceTextureListener = this.f309543d.f309551m;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureUpdated(surface);
        }
    }
}
