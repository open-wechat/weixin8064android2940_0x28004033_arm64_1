package op0;

/* loaded from: classes5.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final int f321282a;

    /* renamed from: b, reason: collision with root package name */
    public final int f321283b;

    public e(int i16, int i17) {
        this.f321282a = i16;
        this.f321283b = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f321282a == eVar.f321282a && this.f321283b == eVar.f321283b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f321282a) * 31) + Integer.hashCode(this.f321283b);
    }

    public String toString() {
        return "TimbreSelectedPack(preIndex=" + this.f321282a + ", selectedIndex=" + this.f321283b + ')';
    }
}
