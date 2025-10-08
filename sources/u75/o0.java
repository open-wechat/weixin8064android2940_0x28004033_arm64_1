package u75;

/* loaded from: classes5.dex */
public final class o0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f371068a;

    /* renamed from: b, reason: collision with root package name */
    public final int f371069b;

    /* renamed from: c, reason: collision with root package name */
    public final int f371070c;

    /* renamed from: d, reason: collision with root package name */
    public final int f371071d;

    public o0(int i16, int i17, int i18, int i19) {
        this.f371068a = i16;
        this.f371069b = i17;
        this.f371070c = i18;
        this.f371071d = i19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        return this.f371068a == o0Var.f371068a && this.f371069b == o0Var.f371069b && this.f371070c == o0Var.f371070c && this.f371071d == o0Var.f371071d;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f371068a) * 31) + Integer.hashCode(this.f371069b)) * 31) + Integer.hashCode(this.f371070c)) * 31) + Integer.hashCode(this.f371071d);
    }

    public String toString() {
        return "MemberInfo(memberId=" + this.f371068a + ", width=" + this.f371069b + ", height=" + this.f371070c + ", rotate=" + this.f371071d + ')';
    }
}
