package m31;

import android.content.Context;
import android.graphics.SurfaceTexture;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class s extends h {

    /* renamed from: q, reason: collision with root package name */
    public boolean f302179q;

    /* renamed from: r, reason: collision with root package name */
    public int f302180r;

    /* renamed from: s, reason: collision with root package name */
    public int f302181s;

    /* renamed from: t, reason: collision with root package name */
    public pm0.c f302182t;

    public s(Context context) {
        super(context);
        this.f302179q = false;
        this.f302180r = 0;
        this.f302181s = 0;
        this.f302182t = null;
    }

    @Override // m31.h, m31.u
    public pm0.c getAbsSurfaceRenderer() {
        return this.f302182t;
    }

    @Override // m31.h, m31.u
    public int getSurfaceHeight() {
        return this.f302181s;
    }

    @Override // m31.h, m31.u
    public int getSurfaceWidth() {
        return this.f302180r;
    }

    @Override // android.view.TextureView, m31.u
    public boolean isAvailable() {
        return this.f302179q;
    }

    @Override // m31.h, ng.k, android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) {
        m2.j("MicroMsg.ScreenView", "onSurfaceTextureAvailable, surface:" + surfaceTexture + ", width:" + i16 + ", height:" + i17, null);
        try {
            q qVar = new q(this, 1, 2);
            this.f302182t = qVar;
            qVar.u(i16, i17);
            this.f302182t.t(i16, i17);
            setPreviewRenderer(new r(this, 1, 2, i16, i17));
            synchronized (this) {
                this.f302179q = true;
                this.f302180r = i16;
                this.f302181s = i17;
            }
            super.onSurfaceTextureAvailable(surfaceTexture, i16, i17);
        } catch (Exception e16) {
            m2.j("MicroMsg.ScreenView", "onSurfaceTextureAvailable, error:" + e16.getMessage(), null);
        }
    }

    @Override // m31.h, ng.k, android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        m2.j("MicroMsg.ScreenView", "onSurfaceTextureDestroyed, surface:" + surfaceTexture, null);
        pm0.c cVar = this.f302182t;
        if (cVar != null) {
            cVar.n(true);
        }
        super.onSurfaceTextureDestroyed(surfaceTexture);
        return false;
    }

    @Override // m31.h, ng.k, android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i16, int i17) {
        m2.j("MicroMsg.ScreenView", "onSurfaceTextureSizeChanged, surface:" + surfaceTexture + ", width:" + i16 + ", height:" + i17, null);
        super.onSurfaceTextureSizeChanged(surfaceTexture, i16, i17);
    }

    @Override // ng.k, android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
    }
}
