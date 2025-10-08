package ke;

import android.graphics.SurfaceTexture;

/* loaded from: classes12.dex */
public final class s extends md0.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f288686d;

    public s(w wVar) {
        this.f288686d = wVar;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surface, int i16, int i17) {
        kotlin.jvm.internal.o.g(surface, "surface");
        w wVar = this.f288686d;
        if (kotlin.jvm.internal.o.b(surface, wVar.f288715g)) {
            wVar.getClass();
            w.c(wVar);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
        w wVar = this.f288686d;
        if (!kotlin.jvm.internal.o.b(surface, wVar.f288715g)) {
            return false;
        }
        wVar.getClass();
        return false;
    }

    @Override // md0.a, android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
        w wVar = this.f288686d;
        if (kotlin.jvm.internal.o.b(surface, wVar.f288715g)) {
            wVar.getClass();
        }
    }
}
