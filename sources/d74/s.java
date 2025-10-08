package d74;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
import com.tencent.mm.plugin.thumbplayer.view.MMThumbPlayerTextureView;

/* loaded from: classes11.dex */
public final class s implements TextureView.SurfaceTextureListener {

    /* renamed from: d */
    public final /* synthetic */ MMThumbPlayerTextureView f208633d;

    public s(MMThumbPlayerTextureView mMThumbPlayerTextureView) {
        this.f208633d = mMThumbPlayerTextureView;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surface, int i16, int i17) {
        kotlin.jvm.internal.o.g(surface, "surface");
        TextureView.SurfaceTextureListener surfaceTextureListener = this.f208633d.f164567q;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureAvailable(surface, i16, i17);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
        TextureView.SurfaceTextureListener surfaceTextureListener = this.f208633d.f164567q;
        if (surfaceTextureListener == null) {
            return false;
        }
        surfaceTextureListener.onSurfaceTextureDestroyed(surface);
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i16, int i17) {
        kotlin.jvm.internal.o.g(surface, "surface");
        TextureView.SurfaceTextureListener surfaceTextureListener = this.f208633d.f164567q;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureSizeChanged(surface, i16, i17);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
        TextureView.SurfaceTextureListener surfaceTextureListener = this.f208633d.f164567q;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureUpdated(surface);
        }
    }
}
