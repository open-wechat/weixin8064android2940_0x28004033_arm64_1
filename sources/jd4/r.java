package jd4;

/* loaded from: classes3.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public int f279522a;

    /* renamed from: b, reason: collision with root package name */
    public int f279523b;

    /* renamed from: c, reason: collision with root package name */
    public int f279524c;

    /* renamed from: d, reason: collision with root package name */
    public int f279525d;

    /* renamed from: e, reason: collision with root package name */
    public long f279526e;

    public r(int i16, int i17, int i18, int i19, long j16, int i26, kotlin.jvm.internal.i iVar) {
        i16 = (i26 & 1) != 0 ? 0 : i16;
        i17 = (i26 & 2) != 0 ? 0 : i17;
        i18 = (i26 & 4) != 0 ? 0 : i18;
        i19 = (i26 & 8) != 0 ? 0 : i19;
        j16 = (i26 & 16) != 0 ? 0L : j16;
        this.f279522a = i16;
        this.f279523b = i17;
        this.f279524c = i18;
        this.f279525d = i19;
        this.f279526e = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.f279522a == rVar.f279522a && this.f279523b == rVar.f279523b && this.f279524c == rVar.f279524c && this.f279525d == rVar.f279525d && this.f279526e == rVar.f279526e;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.f279522a) * 31) + Integer.hashCode(this.f279523b)) * 31) + Integer.hashCode(this.f279524c)) * 31) + Integer.hashCode(this.f279525d)) * 31) + Long.hashCode(this.f279526e);
    }

    public String toString() {
        return "FloatCardReportData(dismissCalled=" + this.f279522a + ", viewRemoved=" + this.f279523b + ", showCallType=" + this.f279524c + ", permissionStatus=" + this.f279525d + ", duration=" + this.f279526e + ')';
    }
}
