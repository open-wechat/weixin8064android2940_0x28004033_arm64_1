package s75;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public long f353716a;

    /* renamed from: b, reason: collision with root package name */
    public int f353717b;

    public h(long j16, int i16, int i17, kotlin.jvm.internal.i iVar) {
        j16 = (i17 & 1) != 0 ? 0L : j16;
        i16 = (i17 & 2) != 0 ? 0 : i16;
        this.f353716a = j16;
        this.f353717b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f353716a == hVar.f353716a && this.f353717b == hVar.f353717b;
    }

    public int hashCode() {
        return (Long.hashCode(this.f353716a) * 31) + Integer.hashCode(this.f353717b);
    }

    public String toString() {
        return "SortStruct(cost=" + this.f353716a + ", cnt=" + this.f353717b + ')';
    }
}
