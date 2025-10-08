package ol2;

/* loaded from: classes3.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final float f320482a;

    public g(float f16) {
        this.f320482a = f16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && Float.compare(this.f320482a, ((g) obj).f320482a) == 0;
    }

    public int hashCode() {
        return Float.hashCode(this.f320482a);
    }

    public String toString() {
        return "MemoryData(pss=" + this.f320482a + ')';
    }
}
