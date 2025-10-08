package a95;

/* loaded from: classes5.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final int f1844a;

    /* renamed from: b, reason: collision with root package name */
    public final int f1845b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1846c;

    /* renamed from: d, reason: collision with root package name */
    public final int f1847d;

    public d(int i16, int i17, int i18, int i19) {
        this.f1844a = i16;
        this.f1845b = i17;
        this.f1846c = i18;
        this.f1847d = i19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f1844a == dVar.f1844a && this.f1845b == dVar.f1845b && this.f1846c == dVar.f1846c && this.f1847d == dVar.f1847d;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f1844a) * 31) + Integer.hashCode(this.f1845b)) * 31) + Integer.hashCode(this.f1846c)) * 31) + Integer.hashCode(this.f1847d);
    }

    public String toString() {
        return "MemberInfo(memberId=" + this.f1844a + ", width=" + this.f1845b + ", height=" + this.f1846c + ", rotate=" + this.f1847d + ')';
    }
}
