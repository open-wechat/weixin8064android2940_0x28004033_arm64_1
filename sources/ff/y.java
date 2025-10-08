package ff;

/* loaded from: classes5.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public final int f228617a;

    /* renamed from: b, reason: collision with root package name */
    public final int f228618b;

    /* renamed from: c, reason: collision with root package name */
    public final int f228619c;

    public y(int i16, int i17, int i18) {
        this.f228617a = i16;
        this.f228618b = i17;
        this.f228619c = i18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return this.f228617a == yVar.f228617a && this.f228618b == yVar.f228618b && this.f228619c == yVar.f228619c;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f228617a) * 31) + Integer.hashCode(this.f228618b)) * 31) + Integer.hashCode(this.f228619c);
    }

    public String toString() {
        return "Color(colorR=" + this.f228617a + ", colorG=" + this.f228618b + ", colorB=" + this.f228619c + ')';
    }
}
