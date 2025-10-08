package sf2;

import nt0.kc;
import wq4.w74;

/* loaded from: classes2.dex */
public final class x5 implements Comparable {

    /* renamed from: d, reason: collision with root package name */
    public final long f355653d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f355654e;

    /* renamed from: f, reason: collision with root package name */
    public final long f355655f;

    /* renamed from: g, reason: collision with root package name */
    public w74 f355656g;

    public x5(long j16, boolean z16, long j17, w74 w74Var, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 2) != 0 ? false : z16;
        j17 = (i16 & 4) != 0 ? kc.c() : j17;
        w74Var = (i16 & 8) != 0 ? null : w74Var;
        this.f355653d = j16;
        this.f355654e = z16;
        this.f355655f = j17;
        this.f355656g = w74Var;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        x5 other = (x5) obj;
        kotlin.jvm.internal.o.g(other, "other");
        return (int) (other.f355655f - this.f355655f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x5)) {
            return false;
        }
        x5 x5Var = (x5) obj;
        return this.f355653d == x5Var.f355653d && this.f355654e == x5Var.f355654e && this.f355655f == x5Var.f355655f && kotlin.jvm.internal.o.b(this.f355656g, x5Var.f355656g);
    }

    public int hashCode() {
        int iHashCode = ((((Long.hashCode(this.f355653d) * 31) + Boolean.hashCode(this.f355654e)) * 31) + Long.hashCode(this.f355655f)) * 31;
        w74 w74Var = this.f355656g;
        return iHashCode + (w74Var == null ? 0 : w74Var.hashCode());
    }

    public String toString() {
        return "StreamMarkReadStat(feedId=" + this.f355653d + ", isRead=" + this.f355654e + ", timestamp=" + this.f355655f + ", stat=" + this.f355656g + ')';
    }
}
