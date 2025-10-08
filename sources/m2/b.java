package m2;

import kotlin.jvm.internal.i;

/* loaded from: classes12.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final long f302003a;

    /* renamed from: b, reason: collision with root package name */
    public final long f302004b;

    public b(long j16, long j17, i iVar) {
        this.f302003a = j16;
        this.f302004b = j17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return z1.e.a(this.f302003a, bVar.f302003a) && this.f302004b == bVar.f302004b;
    }

    public int hashCode() {
        int i16 = z1.e.f441010e;
        return (Long.hashCode(this.f302003a) * 31) + Long.hashCode(this.f302004b);
    }

    public String toString() {
        return "PointAtTime(point=" + ((Object) z1.e.h(this.f302003a)) + ", time=" + this.f302004b + ')';
    }
}
