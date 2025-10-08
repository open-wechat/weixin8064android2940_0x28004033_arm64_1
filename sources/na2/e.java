package na2;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
import android.view.ViewTreeObserver;

/* loaded from: classes3.dex */
public final class e implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d */
    public final /* synthetic */ h f309541d;

    /* renamed from: e */
    public final /* synthetic */ SurfaceTexture f309542e;

    public e(h hVar, SurfaceTexture surfaceTexture) {
        this.f309541d = hVar;
        this.f309542e = surfaceTexture;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        h hVar = this.f309541d;
        hVar.getRootView().getViewTreeObserver().removeOnPreDrawListener(this);
        TextureView.SurfaceTextureListener surfaceTextureListener = hVar.f309551m;
        if (surfaceTextureListener == null) {
            return true;
        }
        surfaceTextureListener.onSurfaceTextureSizeChanged(this.f309542e, hVar.getWidth(), hVar.getHeight());
        return true;
    }
}
