package sf2;

/* loaded from: classes5.dex */
public final class y5 {

    /* renamed from: a, reason: collision with root package name */
    public final int f355695a;

    /* renamed from: b, reason: collision with root package name */
    public final int f355696b;

    /* renamed from: c, reason: collision with root package name */
    public final int f355697c;

    public y5(int i16, int i17, int i18) {
        this.f355695a = i16;
        this.f355696b = i17;
        this.f355697c = i18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y5)) {
            return false;
        }
        y5 y5Var = (y5) obj;
        return this.f355695a == y5Var.f355695a && this.f355696b == y5Var.f355696b && this.f355697c == y5Var.f355697c;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f355695a) * 31) + Integer.hashCode(this.f355696b)) * 31) + Integer.hashCode(this.f355697c);
    }

    public String toString() {
        return "DynamicIconInfo(iconName=" + this.f355695a + ", iconNodeStartPos=" + this.f355696b + ", iconNodeEndPos=" + this.f355697c + ')';
    }
}
