package i3;

/* loaded from: classes3.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final int f266508a;

    /* renamed from: b, reason: collision with root package name */
    public final int f266509b;

    /* renamed from: c, reason: collision with root package name */
    public final int f266510c;

    /* renamed from: d, reason: collision with root package name */
    public final int f266511d;

    public o(int i16, int i17, int i18, int i19) {
        this.f266508a = i16;
        this.f266509b = i17;
        this.f266510c = i18;
        this.f266511d = i19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f266508a == oVar.f266508a && this.f266509b == oVar.f266509b && this.f266510c == oVar.f266510c && this.f266511d == oVar.f266511d;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f266508a) * 31) + Integer.hashCode(this.f266509b)) * 31) + Integer.hashCode(this.f266510c)) * 31) + Integer.hashCode(this.f266511d);
    }

    public String toString() {
        return "IntRect.fromLTRB(" + this.f266508a + ", " + this.f266509b + ", " + this.f266510c + ", " + this.f266511d + ')';
    }
}
