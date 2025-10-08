package wp0;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f394127a;

    /* renamed from: b, reason: collision with root package name */
    public final long f394128b;

    /* renamed from: c, reason: collision with root package name */
    public final String f394129c;

    public d(String materialID, long j16, String str) {
        kotlin.jvm.internal.o.g(materialID, "materialID");
        this.f394127a = materialID;
        this.f394128b = j16;
        this.f394129c = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return kotlin.jvm.internal.o.b(this.f394127a, dVar.f394127a) && this.f394128b == dVar.f394128b && kotlin.jvm.internal.o.b(this.f394129c, dVar.f394129c);
    }

    public int hashCode() {
        int iHashCode = ((this.f394127a.hashCode() * 31) + Long.hashCode(this.f394128b)) * 31;
        String str = this.f394129c;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "WhenWhereData(materialID=" + this.f394127a + ", timestamp=" + this.f394128b + ", location=" + this.f394129c + ')';
    }
}
