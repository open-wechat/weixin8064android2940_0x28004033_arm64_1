package f85;

/* loaded from: classes13.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final int f227376a;

    /* renamed from: b, reason: collision with root package name */
    public final int f227377b;

    /* renamed from: c, reason: collision with root package name */
    public final int f227378c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f227379d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f227380e;

    public f(int i16, int i17, int i18, boolean z16, boolean z17, int i19, kotlin.jvm.internal.i iVar) {
        z16 = (i19 & 8) != 0 ? false : z16;
        z17 = (i19 & 16) != 0 ? true : z17;
        this.f227376a = i16;
        this.f227377b = i17;
        this.f227378c = i18;
        this.f227379d = z16;
        this.f227380e = z17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f227376a == fVar.f227376a && this.f227377b == fVar.f227377b && this.f227378c == fVar.f227378c && this.f227379d == fVar.f227379d && this.f227380e == fVar.f227380e;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.f227376a) * 31) + Integer.hashCode(this.f227377b)) * 31) + Integer.hashCode(this.f227378c)) * 31) + Boolean.hashCode(this.f227379d)) * 31) + Boolean.hashCode(this.f227380e);
    }

    public String toString() {
        return "RenderInfo(width=" + this.f227376a + ", height=" + this.f227377b + ", rotate=" + this.f227378c + ", mirror=" + this.f227379d + ", centerCrop=" + this.f227380e + ')';
    }
}
