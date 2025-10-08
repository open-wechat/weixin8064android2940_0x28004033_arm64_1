package m31;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.view.Surface;

/* loaded from: classes13.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f302129d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f302130e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SurfaceTexture f302131f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h f302132g;

    public c(h hVar, int i16, int i17, SurfaceTexture surfaceTexture) {
        this.f302132g = hVar;
        this.f302129d = i16;
        this.f302130e = i17;
        this.f302131f = surfaceTexture;
    }

    @Override // java.lang.Runnable
    public void run() {
        h hVar = this.f302132g;
        hVar.getClass();
        SurfaceTexture surfaceTexture = this.f302131f;
        hVar.f302154g = surfaceTexture;
        hVar.f302155h = um0.i.f374260a.k(new Surface(surfaceTexture), null, 0, 0, EGL14.EGL_NO_CONTEXT);
        pm0.c cVar = hVar.f302158n;
        int i16 = this.f302129d;
        int i17 = this.f302130e;
        if (cVar != null) {
            cVar.onSurfaceCreated(null, null);
            hVar.f302158n.t(i16, i17);
            hVar.f302158n.u(i16, i17);
            hVar.f302158n.k(true);
        }
        super/*ng.k*/.onSurfaceTextureAvailable(hVar.f302159o.b(), i16, i17);
        hVar.f302160p.getAndSet(true);
    }
}
