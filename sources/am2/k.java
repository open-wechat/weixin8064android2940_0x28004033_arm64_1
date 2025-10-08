package am2;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final long f4456a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4457b;

    public k(long j16, int i16) {
        this.f4456a = j16;
        this.f4457b = i16;
    }

    public boolean equals(Object obj) {
        k kVar = obj instanceof k ? (k) obj : null;
        return kVar != null && kVar.f4456a == this.f4456a && kVar.f4457b == this.f4457b;
    }

    public int hashCode() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f4456a);
        sb6.append('_');
        sb6.append(this.f4457b);
        return sb6.toString().hashCode();
    }
}
