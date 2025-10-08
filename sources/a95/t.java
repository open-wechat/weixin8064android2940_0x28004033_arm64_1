package a95;

import android.graphics.SurfaceTexture;
import android.util.Size;

/* loaded from: classes12.dex */
public final class t implements k95.h {

    /* renamed from: d, reason: collision with root package name */
    public final SurfaceTexture f1945d;

    /* renamed from: e, reason: collision with root package name */
    public final String f1946e;

    /* renamed from: f, reason: collision with root package name */
    public Size f1947f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f1948g;

    public t(SurfaceTexture surfaceTexture) {
        kotlin.jvm.internal.o.g(surfaceTexture, "surfaceTexture");
        this.f1945d = surfaceTexture;
        this.f1946e = "MicroMsg.ILinkVoIPRenderLogic-" + hashCode() + '-' + surfaceTexture;
        this.f1947f = new Size(0, 0);
    }

    @Override // k95.h
    public boolean getNeedRecreate() {
        return this.f1948g;
    }

    @Override // k95.h
    public Size getRenderSize() {
        return this.f1947f;
    }

    @Override // k95.h
    public Object getRenderTarget() {
        return this.f1945d;
    }

    @Override // k95.h
    public void setNeedRecreate(boolean z16) {
        this.f1948g = z16;
    }
}
