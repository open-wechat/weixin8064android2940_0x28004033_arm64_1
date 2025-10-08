package re3;

import kotlin.jvm.internal.o;
import rd5.q;

/* loaded from: classes11.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final long f344640a;

    /* renamed from: b, reason: collision with root package name */
    public final long f344641b;

    /* renamed from: c, reason: collision with root package name */
    public long f344642c;

    /* renamed from: d, reason: collision with root package name */
    public q f344643d;

    /* renamed from: e, reason: collision with root package name */
    public String f344644e;

    public f(long j16, long j17, long j18, q state, String str) {
        o.g(state, "state");
        this.f344640a = j16;
        this.f344641b = j17;
        this.f344642c = j18;
        this.f344643d = state;
        this.f344644e = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f344640a == fVar.f344640a && this.f344641b == fVar.f344641b && this.f344642c == fVar.f344642c && this.f344643d == fVar.f344643d && o.b(this.f344644e, fVar.f344644e);
    }

    public int hashCode() {
        int iHashCode = ((((((Long.hashCode(this.f344640a) * 31) + Long.hashCode(this.f344641b)) * 31) + Long.hashCode(this.f344642c)) * 31) + this.f344643d.hashCode()) * 31;
        String str = this.f344644e;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "TaskStatusInfo(startTime=" + this.f344640a + ", delayTime=" + this.f344641b + ", runningTime=" + this.f344642c + ", state=" + this.f344643d + ", pool=" + this.f344644e + ')';
    }
}
