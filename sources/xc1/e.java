package xc1;

/* loaded from: classes8.dex */
public final class e extends f {

    /* renamed from: a, reason: collision with root package name */
    public final int f422325a;

    public e(int i16) {
        super(null);
        this.f422325a = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && this.f422325a == ((e) obj).f422325a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f422325a);
    }

    public String toString() {
        return "LESS(version=" + this.f422325a + ')';
    }
}
