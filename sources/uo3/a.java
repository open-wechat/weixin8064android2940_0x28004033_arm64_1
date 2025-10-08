package uo3;

/* loaded from: classes5.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final long f374639a;

    /* renamed from: b, reason: collision with root package name */
    public final int f374640b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f374641c;

    public a(long j16, int i16, boolean z16) {
        this.f374639a = j16;
        this.f374640b = i16;
        this.f374641c = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f374639a == aVar.f374639a && this.f374640b == aVar.f374640b && this.f374641c == aVar.f374641c;
    }

    public int hashCode() {
        return (((Long.hashCode(this.f374639a) * 31) + Integer.hashCode(this.f374640b)) * 31) + Boolean.hashCode(this.f374641c);
    }

    public String toString() {
        return "RecoveryReportData(lastRecoveryTime=" + this.f374639a + ", lastRecoveryType=" + this.f374640b + ", hasRecoveryData=" + this.f374641c + ')';
    }
}
