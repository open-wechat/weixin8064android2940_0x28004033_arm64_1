package to2;

/* loaded from: classes2.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final float f366385a;

    /* renamed from: b, reason: collision with root package name */
    public final float f366386b;

    /* renamed from: c, reason: collision with root package name */
    public final long f366387c;

    public v(float f16, float f17, long j16) {
        this.f366385a = f16;
        this.f366386b = f17;
        this.f366387c = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return Float.compare(this.f366385a, vVar.f366385a) == 0 && Float.compare(this.f366386b, vVar.f366386b) == 0 && this.f366387c == vVar.f366387c;
    }

    public int hashCode() {
        return (((Float.hashCode(this.f366385a) * 31) + Float.hashCode(this.f366386b)) * 31) + Long.hashCode(this.f366387c);
    }

    public String toString() {
        return "LocationInfo(longitude=" + this.f366385a + ", latitude=" + this.f366386b + ", locationTimestamp=" + this.f366387c + ')';
    }

    public /* synthetic */ v(float f16, float f17, long j16, int i16, kotlin.jvm.internal.i iVar) {
        this((i16 & 1) != 0 ? 0.0f : f16, (i16 & 2) != 0 ? 0.0f : f17, (i16 & 4) != 0 ? 0L : j16);
    }
}
