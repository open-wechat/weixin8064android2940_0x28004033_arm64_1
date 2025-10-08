package ki0;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f289573a;

    /* renamed from: b, reason: collision with root package name */
    public final int f289574b;

    /* renamed from: c, reason: collision with root package name */
    public final int f289575c;

    /* renamed from: d, reason: collision with root package name */
    public final int f289576d;

    /* renamed from: e, reason: collision with root package name */
    public final int f289577e;

    /* renamed from: f, reason: collision with root package name */
    public final int f289578f;

    public a(int i16, int i17, int i18, int i19, int i26, int i27) {
        this.f289573a = i16;
        this.f289574b = i17;
        this.f289575c = i18;
        this.f289576d = i19;
        this.f289577e = i26;
        this.f289578f = i27;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f289573a == aVar.f289573a && this.f289574b == aVar.f289574b && this.f289575c == aVar.f289575c && this.f289576d == aVar.f289576d && this.f289577e == aVar.f289577e && this.f289578f == aVar.f289578f;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.f289573a) * 31) + Integer.hashCode(this.f289574b)) * 31) + Integer.hashCode(this.f289575c)) * 31) + Integer.hashCode(this.f289576d)) * 31) + Integer.hashCode(this.f289577e)) * 31) + Integer.hashCode(this.f289578f);
    }

    public String toString() {
        return "NormalFocusModel(micWidth=" + this.f289573a + ", micHeight=" + this.f289574b + ", offestMargin=" + this.f289575c + ", micRightMargin=" + this.f289576d + ", micTopMargin=" + this.f289577e + ", micMargin=" + this.f289578f + ')';
    }
}
