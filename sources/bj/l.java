package bj;

/* loaded from: classes3.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public long f16405a;

    /* renamed from: b, reason: collision with root package name */
    public final long f16406b;

    public l(long j16, long j17, int i16, kotlin.jvm.internal.i iVar) {
        j16 = (i16 & 1) != 0 ? 0L : j16;
        j17 = (i16 & 2) != 0 ? 0L : j17;
        this.f16405a = j16;
        this.f16406b = j17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f16405a == lVar.f16405a && this.f16406b == lVar.f16406b;
    }

    public int hashCode() {
        return (Long.hashCode(this.f16405a) * 31) + Long.hashCode(this.f16406b);
    }

    public String toString() {
        return "Info(initTime=" + this.f16405a + ", renderStartTime=" + this.f16406b + ')';
    }
}
