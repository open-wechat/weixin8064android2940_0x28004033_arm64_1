package gv;

/* loaded from: classes5.dex */
public final class i0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f256278a;

    /* renamed from: b, reason: collision with root package name */
    public final int f256279b;

    /* renamed from: c, reason: collision with root package name */
    public final int f256280c;

    /* renamed from: d, reason: collision with root package name */
    public final int f256281d;

    /* renamed from: e, reason: collision with root package name */
    public final int f256282e;

    public i0(int i16, int i17, int i18, int i19, int i26) {
        this.f256278a = i16;
        this.f256279b = i17;
        this.f256280c = i18;
        this.f256281d = i19;
        this.f256282e = i26;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return this.f256278a == i0Var.f256278a && this.f256279b == i0Var.f256279b && this.f256280c == i0Var.f256280c && this.f256281d == i0Var.f256281d && this.f256282e == i0Var.f256282e;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.f256278a) * 31) + Integer.hashCode(this.f256279b)) * 31) + Integer.hashCode(this.f256280c)) * 31) + Integer.hashCode(this.f256281d)) * 31) + Integer.hashCode(this.f256282e);
    }

    public String toString() {
        return "BrandCoverViewAttribute(left=" + this.f256278a + ", top=" + this.f256279b + ", width=" + this.f256280c + ", height=" + this.f256281d + ", hide=" + this.f256282e + ')';
    }
}
