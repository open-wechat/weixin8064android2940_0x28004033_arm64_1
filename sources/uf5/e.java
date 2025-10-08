package uf5;

import android.graphics.SurfaceTexture;
import android.view.TextureView;

/* loaded from: classes12.dex */
public class e implements TextureView.SurfaceTextureListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextureView.SurfaceTextureListener f372731d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f372732e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextureView f372733f;

    public e(c cVar, TextureView.SurfaceTextureListener surfaceTextureListener, boolean z16, TextureView textureView) {
        this.f372731d = surfaceTextureListener;
        this.f372732e = z16;
        this.f372733f = textureView;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) {
        TextureView.SurfaceTextureListener surfaceTextureListener = this.f372731d;
        if (surfaceTextureListener == null || this.f372732e) {
            return;
        }
        surfaceTextureListener.onSurfaceTextureAvailable(surfaceTexture, i16, i17);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        TextureView.SurfaceTextureListener surfaceTextureListener = this.f372731d;
        if (surfaceTextureListener == null || this.f372732e) {
            return true;
        }
        return surfaceTextureListener.onSurfaceTextureDestroyed(surfaceTexture);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i16, int i17) {
        TextureView.SurfaceTextureListener surfaceTextureListener = this.f372731d;
        if (surfaceTextureListener == null || this.f372732e) {
            return;
        }
        surfaceTextureListener.onSurfaceTextureSizeChanged(surfaceTexture, i16, i17);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        TextureView.SurfaceTextureListener surfaceTextureListener = this.f372731d;
        if (surfaceTextureListener != null && !this.f372732e) {
            surfaceTextureListener.onSurfaceTextureUpdated(surfaceTexture);
        }
        this.f372733f.postOnAnimation(new d(this));
    }
}
