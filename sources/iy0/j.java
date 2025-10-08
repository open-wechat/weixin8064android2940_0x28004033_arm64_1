package iy0;

/* loaded from: classes11.dex */
public class j implements Comparable {

    /* renamed from: d, reason: collision with root package name */
    public final long f275079d;

    /* renamed from: e, reason: collision with root package name */
    public final long f275080e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f275081f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f275082g;

    public j(long j16, long j17, Object obj) {
        this.f275079d = j16;
        this.f275080e = j17;
        this.f275081f = obj;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        long j16 = ((j) obj).f275079d;
        long j17 = this.f275079d;
        if (j17 < j16) {
            return -1;
        }
        return j17 > j16 ? 1 : 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j.class != obj.getClass()) {
            return false;
        }
        j jVar = (j) obj;
        if (this.f275080e != jVar.f275080e) {
            return false;
        }
        Object obj2 = jVar.f275081f;
        Object obj3 = this.f275081f;
        if (obj3 == null) {
            if (obj2 != null) {
                return false;
            }
        } else if (!obj3.equals(obj2)) {
            return false;
        }
        return this.f275079d == jVar.f275079d;
    }

    public int hashCode() {
        long j16 = this.f275080e;
        int i16 = (((int) (j16 ^ (j16 >>> 32))) + 31) * 31;
        Object obj = this.f275081f;
        int iHashCode = (i16 + (obj == null ? 0 : obj.hashCode())) * 31;
        long j17 = this.f275079d;
        return iHashCode + ((int) ((j17 >>> 32) ^ j17));
    }

    public String toString() {
        return "offset " + this.f275079d + ", length " + this.f275080e + ", metadata " + this.f275081f + ", isDeflateCompressed " + this.f275082g;
    }

    public j(long j16, long j17, Object obj, boolean z16) {
        this.f275079d = j16;
        this.f275080e = j17;
        this.f275081f = obj;
        this.f275082g = z16;
    }
}
