package ou;

/* loaded from: classes5.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final int f322433a;

    /* renamed from: b, reason: collision with root package name */
    public final int f322434b;

    /* renamed from: c, reason: collision with root package name */
    public final int f322435c;

    /* renamed from: d, reason: collision with root package name */
    public final int f322436d;

    /* renamed from: e, reason: collision with root package name */
    public final int f322437e;

    public r(int i16, int i17, int i18, int i19, int i26) {
        this.f322433a = i16;
        this.f322434b = i17;
        this.f322435c = i18;
        this.f322436d = i19;
        this.f322437e = i26;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.f322433a == rVar.f322433a && this.f322434b == rVar.f322434b && this.f322435c == rVar.f322435c && this.f322436d == rVar.f322436d && this.f322437e == rVar.f322437e;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.f322433a) * 31) + Integer.hashCode(this.f322434b)) * 31) + Integer.hashCode(this.f322435c)) * 31) + Integer.hashCode(this.f322436d)) * 31) + Integer.hashCode(this.f322437e);
    }

    public String toString() {
        return "BrandCoverViewAttribute(left=" + this.f322433a + ", top=" + this.f322434b + ", width=" + this.f322435c + ", height=" + this.f322436d + ", hide=" + this.f322437e + ')';
    }
}
