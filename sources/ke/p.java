package ke;

import android.graphics.SurfaceTexture;
import io.flutter.embedding.android.FlutterTextureView;

/* loaded from: classes12.dex */
public final class p extends md0.a {

    /* renamed from: d */
    public final /* synthetic */ w f288674d;

    /* renamed from: e */
    public final /* synthetic */ FlutterTextureView f288675e;

    public p(w wVar, FlutterTextureView flutterTextureView) {
        this.f288674d = wVar;
        this.f288675e = flutterTextureView;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surface, int i16, int i17) {
        kotlin.jvm.internal.o.g(surface, "surface");
        w wVar = this.f288674d;
        if (kotlin.jvm.internal.o.b(wVar.getRenderSurface(), this.f288675e)) {
            int i18 = w.f288711n;
            w.c(wVar);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
        if (!kotlin.jvm.internal.o.b(this.f288674d.getRenderSurface(), this.f288675e)) {
            return false;
        }
        int i16 = w.f288711n;
        return false;
    }
}
