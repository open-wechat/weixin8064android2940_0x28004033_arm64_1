package qe0;

/* loaded from: classes3.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final int f335921a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f335922b;

    public o(int i16, boolean z16) {
        this.f335921a = i16;
        this.f335922b = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f335921a == oVar.f335921a && this.f335922b == oVar.f335922b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f335921a) * 31) + Boolean.hashCode(this.f335922b);
    }

    public String toString() {
        return "FuncState(funcType=" + this.f335921a + ", isSelect=" + this.f335922b + ')';
    }
}
