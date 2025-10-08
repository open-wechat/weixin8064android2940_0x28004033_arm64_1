package wn4;

/* loaded from: classes5.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final int f394024a;

    /* renamed from: b, reason: collision with root package name */
    public final int f394025b;

    public d(int i16, int i17) {
        this.f394024a = i16;
        this.f394025b = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f394024a == dVar.f394024a && this.f394025b == dVar.f394025b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f394024a) * 31) + Integer.hashCode(this.f394025b);
    }

    public String toString() {
        return "LocateResult(startIndex=" + this.f394024a + ", endIndex=" + this.f394025b + ')';
    }
}
