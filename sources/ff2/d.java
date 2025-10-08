package ff2;

/* loaded from: classes2.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f228663a;

    /* renamed from: b, reason: collision with root package name */
    public final int f228664b;

    /* renamed from: c, reason: collision with root package name */
    public final int f228665c;

    /* renamed from: d, reason: collision with root package name */
    public long f228666d;

    /* renamed from: e, reason: collision with root package name */
    public int f228667e;

    public d(boolean z16, int i16, int i17, long j16, int i18, int i19, kotlin.jvm.internal.i iVar) {
        i18 = (i19 & 16) != 0 ? 0 : i18;
        this.f228663a = z16;
        this.f228664b = i16;
        this.f228665c = i17;
        this.f228666d = j16;
        this.f228667e = i18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f228663a == dVar.f228663a && this.f228664b == dVar.f228664b && this.f228665c == dVar.f228665c && this.f228666d == dVar.f228666d && this.f228667e == dVar.f228667e;
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.f228663a) * 31) + Integer.hashCode(this.f228664b)) * 31) + Integer.hashCode(this.f228665c)) * 31) + Long.hashCode(this.f228666d)) * 31) + Integer.hashCode(this.f228667e);
    }

    public String toString() {
        return "StatusInfo(success=" + this.f228663a + ", memberShipStatus=" + this.f228664b + ", visitorMemberStatus=" + this.f228665c + ", expireTime=" + this.f228666d + ", repeatCount=" + this.f228667e + ')';
    }
}
