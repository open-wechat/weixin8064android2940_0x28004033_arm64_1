package l72;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final int f296361a;

    /* renamed from: b, reason: collision with root package name */
    public final int f296362b;

    public e(int i16, int i17) {
        this.f296361a = i16;
        this.f296362b = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f296361a == eVar.f296361a && this.f296362b == eVar.f296362b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f296361a) * 31) + Integer.hashCode(this.f296362b);
    }

    public String toString() {
        return "ShowingPagLocation(marginLeft=" + this.f296361a + ", marginTop=" + this.f296362b + ')';
    }
}
