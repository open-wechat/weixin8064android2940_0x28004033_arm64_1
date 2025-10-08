package ke;

import io.flutter.embedding.android.SwapTextureViewRenderSurface;
import io.flutter.embedding.engine.renderer.SwapRenderSurface;

/* loaded from: classes12.dex */
public final class t implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SwapRenderSurface f288691d;

    /* renamed from: e */
    public final /* synthetic */ w f288692e;

    public t(SwapRenderSurface swapRenderSurface, w wVar) {
        this.f288691d = swapRenderSurface;
        this.f288692e = wVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SwapRenderSurface swapRenderSurface = this.f288691d;
        ((SwapTextureViewRenderSurface) swapRenderSurface).setSurfaceTextureListener(new md0.w(((SwapTextureViewRenderSurface) swapRenderSurface).getSurfaceTextureListener(), new s(this.f288692e)));
    }
}
