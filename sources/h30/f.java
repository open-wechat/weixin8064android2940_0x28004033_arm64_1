package h30;

/* loaded from: classes5.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final int f258634a;

    /* renamed from: b, reason: collision with root package name */
    public final int f258635b;

    public f(int i16, int i17) {
        this.f258634a = i16;
        this.f258635b = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f258634a == fVar.f258634a && this.f258635b == fVar.f258635b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f258634a) * 31) + Integer.hashCode(this.f258635b);
    }

    public String toString() {
        return "ImgBaseInfo(width=" + this.f258634a + ", height=" + this.f258635b + ')';
    }
}
