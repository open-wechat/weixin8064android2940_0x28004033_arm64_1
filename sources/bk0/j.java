package bk0;

/* loaded from: classes5.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final int f16578a;

    /* renamed from: b, reason: collision with root package name */
    public final int f16579b;

    /* renamed from: c, reason: collision with root package name */
    public final int f16580c;

    /* renamed from: d, reason: collision with root package name */
    public final int f16581d;

    /* renamed from: e, reason: collision with root package name */
    public final int f16582e;

    /* renamed from: f, reason: collision with root package name */
    public final int f16583f;

    public j(int i16, int i17, int i18, int i19, int i26, int i27) {
        this.f16578a = i16;
        this.f16579b = i17;
        this.f16580c = i18;
        this.f16581d = i19;
        this.f16582e = i26;
        this.f16583f = i27;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f16578a == jVar.f16578a && this.f16579b == jVar.f16579b && this.f16580c == jVar.f16580c && this.f16581d == jVar.f16581d && this.f16582e == jVar.f16582e && this.f16583f == jVar.f16583f;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.f16578a) * 31) + Integer.hashCode(this.f16579b)) * 31) + Integer.hashCode(this.f16580c)) * 31) + Integer.hashCode(this.f16581d)) * 31) + Integer.hashCode(this.f16582e)) * 31) + Integer.hashCode(this.f16583f);
    }

    public String toString() {
        return "CommonCoverViewPositionAndSize(x=" + this.f16578a + ", y=" + this.f16579b + ", width=" + this.f16580c + ", height=" + this.f16581d + ", zIndex=" + this.f16582e + ", hide=" + this.f16583f + ')';
    }
}
