package u75;

import android.graphics.SurfaceTexture;

/* loaded from: classes5.dex */
public final class w2 {

    /* renamed from: a, reason: collision with root package name */
    public final SurfaceTexture f371248a;

    /* renamed from: b, reason: collision with root package name */
    public final l85.f f371249b;

    public w2(SurfaceTexture surfaceTexture, l85.f texObj) {
        kotlin.jvm.internal.o.g(surfaceTexture, "surfaceTexture");
        kotlin.jvm.internal.o.g(texObj, "texObj");
        this.f371248a = surfaceTexture;
        this.f371249b = texObj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w2)) {
            return false;
        }
        w2 w2Var = (w2) obj;
        return kotlin.jvm.internal.o.b(this.f371248a, w2Var.f371248a) && kotlin.jvm.internal.o.b(this.f371249b, w2Var.f371249b);
    }

    public int hashCode() {
        return (this.f371248a.hashCode() * 31) + this.f371249b.hashCode();
    }

    public String toString() {
        return "SurfaceTextureInfoHolder(surfaceTexture=" + this.f371248a + ", texObj=" + this.f371249b + ')';
    }
}
