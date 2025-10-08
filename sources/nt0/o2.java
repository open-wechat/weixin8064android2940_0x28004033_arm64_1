package nt0;

/* loaded from: classes4.dex */
public final class o2 {

    /* renamed from: a, reason: collision with root package name */
    public final int f314359a;

    /* renamed from: b, reason: collision with root package name */
    public final int f314360b;

    /* renamed from: c, reason: collision with root package name */
    public final int f314361c;

    /* renamed from: d, reason: collision with root package name */
    public final int f314362d;

    public o2(int i16, int i17, int i18, int i19) {
        this.f314359a = i16;
        this.f314360b = i17;
        this.f314361c = i18;
        this.f314362d = i19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o2)) {
            return false;
        }
        o2 o2Var = (o2) obj;
        return this.f314359a == o2Var.f314359a && this.f314360b == o2Var.f314360b && this.f314361c == o2Var.f314361c && this.f314362d == o2Var.f314362d;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f314359a) * 31) + Integer.hashCode(this.f314360b)) * 31) + Integer.hashCode(this.f314361c)) * 31) + Integer.hashCode(this.f314362d);
    }

    public String toString() {
        return "EditorExtraUIParams(marginLeft=" + this.f314359a + ", marginTop=" + this.f314360b + ", marginRight=" + this.f314361c + ", marginBottom=" + this.f314362d + ')';
    }
}
