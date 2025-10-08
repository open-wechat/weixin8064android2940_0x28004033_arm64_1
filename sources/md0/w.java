package md0;

import android.graphics.SurfaceTexture;
import android.view.TextureView;

/* loaded from: classes11.dex */
public final class w implements TextureView.SurfaceTextureListener {

    /* renamed from: d, reason: collision with root package name */
    public final TextureView.SurfaceTextureListener f303929d;

    /* renamed from: e, reason: collision with root package name */
    public final TextureView.SurfaceTextureListener f303930e;

    public w(TextureView.SurfaceTextureListener surfaceTextureListener, TextureView.SurfaceTextureListener newListener) {
        kotlin.jvm.internal.o.g(newListener, "newListener");
        this.f303929d = surfaceTextureListener;
        this.f303930e = newListener;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surface, int i16, int i17) {
        kotlin.jvm.internal.o.g(surface, "surface");
        TextureView.SurfaceTextureListener surfaceTextureListener = this.f303929d;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureAvailable(surface, i16, i17);
        }
        this.f303930e.onSurfaceTextureAvailable(surface, i16, i17);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
        TextureView.SurfaceTextureListener surfaceTextureListener = this.f303929d;
        return (surfaceTextureListener != null ? surfaceTextureListener.onSurfaceTextureDestroyed(surface) : true) || this.f303930e.onSurfaceTextureDestroyed(surface);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i16, int i17) {
        kotlin.jvm.internal.o.g(surface, "surface");
        TextureView.SurfaceTextureListener surfaceTextureListener = this.f303929d;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureSizeChanged(surface, i16, i17);
        }
        this.f303930e.onSurfaceTextureSizeChanged(surface, i16, i17);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
        TextureView.SurfaceTextureListener surfaceTextureListener = this.f303929d;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureUpdated(surface);
        }
        this.f303930e.onSurfaceTextureUpdated(surface);
    }
}
