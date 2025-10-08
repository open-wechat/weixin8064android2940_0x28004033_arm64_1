package ik2;

import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import wq4.al2;

/* loaded from: classes5.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f270563a;

    /* renamed from: b, reason: collision with root package name */
    public final long f270564b;

    /* renamed from: c, reason: collision with root package name */
    public long f270565c;

    /* renamed from: d, reason: collision with root package name */
    public final al2 f270566d;

    public a(int i16, long j16, long j17, al2 contextObj, int i17, i iVar) {
        i16 = (i17 & 1) != 0 ? 0 : i16;
        j16 = (i17 & 2) != 0 ? 0L : j16;
        j17 = (i17 & 4) != 0 ? 0L : j17;
        o.g(contextObj, "contextObj");
        this.f270563a = i16;
        this.f270564b = j16;
        this.f270565c = j17;
        this.f270566d = contextObj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f270563a == aVar.f270563a && this.f270564b == aVar.f270564b && this.f270565c == aVar.f270565c && o.b(this.f270566d, aVar.f270566d);
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f270563a) * 31) + Long.hashCode(this.f270564b)) * 31) + Long.hashCode(this.f270565c)) * 31) + this.f270566d.hashCode();
    }

    public String toString() {
        return "FinderProcessOut(processId=" + this.f270563a + ", inTime=" + this.f270564b + ", outTime=" + this.f270565c + ", contextObj=" + this.f270566d + ')';
    }
}
