package u75;

import android.graphics.SurfaceTexture;
import android.util.Size;

/* loaded from: classes12.dex */
public final class v2 implements h85.h {

    /* renamed from: d, reason: collision with root package name */
    public final SurfaceTexture f371238d;

    /* renamed from: e, reason: collision with root package name */
    public final String f371239e;

    /* renamed from: f, reason: collision with root package name */
    public Size f371240f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f371241g;

    public v2(SurfaceTexture surfaceTexture) {
        kotlin.jvm.internal.o.g(surfaceTexture, "surfaceTexture");
        this.f371238d = surfaceTexture;
        this.f371239e = "MicroMsg.ILinkVoIPRenderLogic-" + hashCode() + '-' + surfaceTexture;
        this.f371240f = new Size(0, 0);
    }

    @Override // h85.h
    public boolean getNeedRecreate() {
        return this.f371241g;
    }

    @Override // h85.h
    public Size getRenderSize() {
        return this.f371240f;
    }

    @Override // h85.h
    public Object getRenderTarget() {
        return this.f371238d;
    }

    @Override // h85.h
    public void setNeedRecreate(boolean z16) {
        this.f371241g = z16;
    }
}
