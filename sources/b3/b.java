package b3;

/* loaded from: classes12.dex */
public final class b implements x {

    /* renamed from: b, reason: collision with root package name */
    public final int f11453b;

    public b(int i16) {
        this.f11453b = i16;
    }

    @Override // b3.x
    public h a(h hVar) {
        return hVar;
    }

    @Override // b3.x
    public int b(int i16) {
        return i16;
    }

    @Override // b3.x
    public r c(r fontWeight) {
        kotlin.jvm.internal.o.g(fontWeight, "fontWeight");
        int i16 = this.f11453b;
        return (i16 == 0 || i16 == Integer.MAX_VALUE) ? fontWeight : new r(ji5.p.f(fontWeight.f11487d + i16, 1, 1000));
    }

    @Override // b3.x
    public int d(int i16) {
        return i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f11453b == ((b) obj).f11453b;
    }

    public int hashCode() {
        return Integer.hashCode(this.f11453b);
    }

    public String toString() {
        return "AndroidFontResolveInterceptor(fontWeightAdjustment=" + this.f11453b + ')';
    }
}
