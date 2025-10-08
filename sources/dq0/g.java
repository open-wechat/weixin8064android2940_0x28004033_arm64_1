package dq0;

/* loaded from: classes5.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final int f215440a;

    /* renamed from: b, reason: collision with root package name */
    public final int f215441b;

    public g(int i16, int i17) {
        this.f215440a = i16;
        this.f215441b = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f215440a == gVar.f215440a && this.f215441b == gVar.f215441b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f215440a) * 31) + Integer.hashCode(this.f215441b);
    }

    public String toString() {
        return "TextStyleSelectedPack(preIndex=" + this.f215440a + ", selectedIndex=" + this.f215441b + ')';
    }
}
