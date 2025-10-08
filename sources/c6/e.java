package c6;

/* loaded from: classes11.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public final String f19710a;

    /* renamed from: b, reason: collision with root package name */
    public final Long f19711b;

    public e(String str, long j16) {
        this.f19710a = str;
        this.f19711b = Long.valueOf(j16);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (!this.f19710a.equals(eVar.f19710a)) {
            return false;
        }
        Long l16 = eVar.f19711b;
        Long l17 = this.f19711b;
        return l17 != null ? l17.equals(l16) : l16 == null;
    }

    public int hashCode() {
        int iHashCode = this.f19710a.hashCode() * 31;
        Long l16 = this.f19711b;
        return iHashCode + (l16 != null ? l16.hashCode() : 0);
    }
}
