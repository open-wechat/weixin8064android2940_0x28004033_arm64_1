package m31;

import android.graphics.SurfaceTexture;

/* loaded from: classes13.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f302135d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f302136e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h f302137f;

    public d(h hVar, int i16, int i17) {
        this.f302137f = hVar;
        this.f302135d = i16;
        this.f302136e = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        h hVar = this.f302137f;
        SurfaceTexture surfaceTextureB = hVar.f302159o.b();
        int i16 = this.f302135d;
        int i17 = this.f302136e;
        super/*ng.k*/.onSurfaceTextureSizeChanged(surfaceTextureB, i16, i17);
        hVar.f302158n.t(i16, i17);
    }
}
