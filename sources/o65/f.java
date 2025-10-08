package o65;

/* loaded from: classes13.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public int f316914a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f316915b;

    /* renamed from: c, reason: collision with root package name */
    public int f316916c;

    /* renamed from: d, reason: collision with root package name */
    public int f316917d;

    /* renamed from: e, reason: collision with root package name */
    public int f316918e;

    public f(int i16, boolean z16, int i17, int i18, int i19, int i26, kotlin.jvm.internal.i iVar) {
        i16 = (i26 & 1) != 0 ? 0 : i16;
        z16 = (i26 & 2) != 0 ? false : z16;
        i17 = (i26 & 4) != 0 ? 0 : i17;
        i18 = (i26 & 8) != 0 ? 0 : i18;
        i19 = (i26 & 16) != 0 ? 0 : i19;
        this.f316914a = i16;
        this.f316915b = z16;
        this.f316916c = i17;
        this.f316917d = i18;
        this.f316918e = i19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f316914a == fVar.f316914a && this.f316915b == fVar.f316915b && this.f316916c == fVar.f316916c && this.f316917d == fVar.f316917d && this.f316918e == fVar.f316918e;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.f316914a) * 31) + Boolean.hashCode(this.f316915b)) * 31) + Integer.hashCode(this.f316916c)) * 31) + Integer.hashCode(this.f316917d)) * 31) + Integer.hashCode(this.f316918e);
    }

    public String toString() {
        return "ExternInputTextureInfo(textureId=" + this.f316914a + ", isOES=" + this.f316915b + ", width=" + this.f316916c + ", height=" + this.f316917d + ", rotate=" + this.f316918e + ')';
    }
}
