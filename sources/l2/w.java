package l2;

import java.util.List;

/* loaded from: classes12.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final long f295267a;

    /* renamed from: b, reason: collision with root package name */
    public final long f295268b;

    /* renamed from: c, reason: collision with root package name */
    public final long f295269c;

    /* renamed from: d, reason: collision with root package name */
    public final long f295270d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f295271e;

    /* renamed from: f, reason: collision with root package name */
    public final int f295272f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f295273g;

    /* renamed from: h, reason: collision with root package name */
    public final List f295274h;

    /* renamed from: i, reason: collision with root package name */
    public final long f295275i;

    public w(long j16, long j17, long j18, long j19, boolean z16, int i16, boolean z17, List list, long j26, kotlin.jvm.internal.i iVar) {
        this.f295267a = j16;
        this.f295268b = j17;
        this.f295269c = j18;
        this.f295270d = j19;
        this.f295271e = z16;
        this.f295272f = i16;
        this.f295273g = z17;
        this.f295274h = list;
        this.f295275i = j26;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        if (r.a(this.f295267a, wVar.f295267a) && this.f295268b == wVar.f295268b && z1.e.a(this.f295269c, wVar.f295269c) && z1.e.a(this.f295270d, wVar.f295270d) && this.f295271e == wVar.f295271e) {
            return (this.f295272f == wVar.f295272f) && this.f295273g == wVar.f295273g && kotlin.jvm.internal.o.b(this.f295274h, wVar.f295274h) && z1.e.a(this.f295275i, wVar.f295275i);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = ((Long.hashCode(this.f295267a) * 31) + Long.hashCode(this.f295268b)) * 31;
        int i16 = z1.e.f441010e;
        int iHashCode2 = (((iHashCode + Long.hashCode(this.f295269c)) * 31) + Long.hashCode(this.f295270d)) * 31;
        boolean z16 = this.f295271e;
        int i17 = z16;
        if (z16 != 0) {
            i17 = 1;
        }
        int iHashCode3 = (((iHashCode2 + i17) * 31) + Integer.hashCode(this.f295272f)) * 31;
        boolean z17 = this.f295273g;
        return ((((iHashCode3 + (z17 ? 1 : z17 ? 1 : 0)) * 31) + this.f295274h.hashCode()) * 31) + Long.hashCode(this.f295275i);
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("PointerInputEventData(id=");
        sb6.append((Object) r.b(this.f295267a));
        sb6.append(", uptime=");
        sb6.append(this.f295268b);
        sb6.append(", positionOnScreen=");
        sb6.append((Object) z1.e.h(this.f295269c));
        sb6.append(", position=");
        sb6.append((Object) z1.e.h(this.f295270d));
        sb6.append(", down=");
        sb6.append(this.f295271e);
        sb6.append(", type=");
        int i16 = this.f295272f;
        sb6.append((Object) (i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? "Unknown" : "Eraser" : "Stylus" : "Mouse" : "Touch"));
        sb6.append(", issuesEnterExit=");
        sb6.append(this.f295273g);
        sb6.append(", historical=");
        sb6.append(this.f295274h);
        sb6.append(", scrollDelta=");
        sb6.append((Object) z1.e.h(this.f295275i));
        sb6.append(')');
        return sb6.toString();
    }
}
