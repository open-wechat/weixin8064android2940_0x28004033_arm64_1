package se2;

/* loaded from: classes3.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final int f355078a;

    /* renamed from: b, reason: collision with root package name */
    public final int f355079b;

    /* renamed from: c, reason: collision with root package name */
    public final int f355080c;

    /* renamed from: d, reason: collision with root package name */
    public final int f355081d;

    /* renamed from: e, reason: collision with root package name */
    public final int f355082e;

    public o(int i16, int i17, int i18, int i19, int i26) {
        this.f355078a = i16;
        this.f355079b = i17;
        this.f355080c = i18;
        this.f355081d = i19;
        this.f355082e = i26;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f355078a == oVar.f355078a && this.f355079b == oVar.f355079b && this.f355080c == oVar.f355080c && this.f355081d == oVar.f355081d && this.f355082e == oVar.f355082e;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.f355078a) * 31) + Integer.hashCode(this.f355079b)) * 31) + Integer.hashCode(this.f355080c)) * 31) + Integer.hashCode(this.f355081d)) * 31) + Integer.hashCode(this.f355082e);
    }

    public String toString() {
        return "GiftLayoutParams(iconSize=" + this.f355078a + ", layoutBottomMargin=" + this.f355079b + ", line1BottomMargin=" + this.f355080c + ", line1InsideItemMargin=" + this.f355081d + ", line2InsideItemMargin=" + this.f355082e + ')';
    }
}
