package a95;

import android.graphics.SurfaceTexture;

/* loaded from: classes5.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final SurfaceTexture f1950a;

    /* renamed from: b, reason: collision with root package name */
    public final m95.f f1951b;

    public u(SurfaceTexture surfaceTexture, m95.f texObj) {
        kotlin.jvm.internal.o.g(surfaceTexture, "surfaceTexture");
        kotlin.jvm.internal.o.g(texObj, "texObj");
        this.f1950a = surfaceTexture;
        this.f1951b = texObj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return kotlin.jvm.internal.o.b(this.f1950a, uVar.f1950a) && kotlin.jvm.internal.o.b(this.f1951b, uVar.f1951b);
    }

    public int hashCode() {
        return (this.f1950a.hashCode() * 31) + this.f1951b.hashCode();
    }

    public String toString() {
        return "SurfaceTextureInfoHolder(surfaceTexture=" + this.f1950a + ", texObj=" + this.f1951b + ')';
    }
}
