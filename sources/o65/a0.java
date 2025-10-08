package o65;

import android.graphics.SurfaceTexture;

/* loaded from: classes13.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f316892a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f316893b;

    /* renamed from: c, reason: collision with root package name */
    public final int f316894c;

    /* renamed from: d, reason: collision with root package name */
    public final int f316895d;

    /* renamed from: e, reason: collision with root package name */
    public final int f316896e;

    /* renamed from: f, reason: collision with root package name */
    public final SurfaceTexture f316897f;

    public a0(int i16, boolean z16, int i17, int i18, int i19, SurfaceTexture surfaceTexture) {
        this.f316892a = i16;
        this.f316893b = z16;
        this.f316894c = i17;
        this.f316895d = i18;
        this.f316896e = i19;
        this.f316897f = surfaceTexture;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return this.f316892a == a0Var.f316892a && this.f316893b == a0Var.f316893b && this.f316894c == a0Var.f316894c && this.f316895d == a0Var.f316895d && this.f316896e == a0Var.f316896e && kotlin.jvm.internal.o.b(this.f316897f, a0Var.f316897f);
    }

    public int hashCode() {
        int iHashCode = ((((((((Integer.hashCode(this.f316892a) * 31) + Boolean.hashCode(this.f316893b)) * 31) + Integer.hashCode(this.f316894c)) * 31) + Integer.hashCode(this.f316895d)) * 31) + Integer.hashCode(this.f316896e)) * 31;
        SurfaceTexture surfaceTexture = this.f316897f;
        return iHashCode + (surfaceTexture == null ? 0 : surfaceTexture.hashCode());
    }

    public String toString() {
        return "InputTextureData(textureId=" + this.f316892a + ", isOES=" + this.f316893b + ", width=" + this.f316894c + ", height=" + this.f316895d + ", rotate=" + this.f316896e + ", surfaceTexture=" + this.f316897f + ')';
    }
}
