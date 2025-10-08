package ak2;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final long f4092a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4093b;

    /* renamed from: c, reason: collision with root package name */
    public final int f4094c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f4095d;

    public e(long j16, int i16, int i17, boolean z16) {
        this.f4092a = j16;
        this.f4093b = i16;
        this.f4094c = i17;
        this.f4095d = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f4092a == eVar.f4092a && this.f4093b == eVar.f4093b && this.f4094c == eVar.f4094c && this.f4095d == eVar.f4095d;
    }

    public int hashCode() {
        return (((((Long.hashCode(this.f4092a) * 31) + Integer.hashCode(this.f4093b)) * 31) + Integer.hashCode(this.f4094c)) * 31) + Boolean.hashCode(this.f4095d);
    }

    public String toString() {
        return "liveId:" + this.f4092a + ", playOffset:" + this.f4093b + ",totalDuration:" + this.f4094c + ",forceReq:" + this.f4095d;
    }
}
