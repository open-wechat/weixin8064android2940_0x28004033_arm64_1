package h1;

/* loaded from: classes12.dex */
public final class x implements y2 {

    /* renamed from: a, reason: collision with root package name */
    public final long f257836a;

    /* renamed from: b, reason: collision with root package name */
    public final long f257837b;

    /* renamed from: c, reason: collision with root package name */
    public final long f257838c;

    /* renamed from: d, reason: collision with root package name */
    public final long f257839d;

    /* renamed from: e, reason: collision with root package name */
    public final long f257840e;

    /* renamed from: f, reason: collision with root package name */
    public final long f257841f;

    /* renamed from: g, reason: collision with root package name */
    public final long f257842g;

    /* renamed from: h, reason: collision with root package name */
    public final long f257843h;

    public x(long j16, long j17, long j18, long j19, long j26, long j27, long j28, long j29, kotlin.jvm.internal.i iVar) {
        this.f257836a = j16;
        this.f257837b = j17;
        this.f257838c = j18;
        this.f257839d = j19;
        this.f257840e = j26;
        this.f257841f = j27;
        this.f257842g = j28;
        this.f257843h = j29;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !kotlin.jvm.internal.o.b(kotlin.jvm.internal.i0.a(x.class), kotlin.jvm.internal.i0.a(obj.getClass()))) {
            return false;
        }
        x xVar = (x) obj;
        return a2.y.c(this.f257836a, xVar.f257836a) && a2.y.c(this.f257837b, xVar.f257837b) && a2.y.c(this.f257838c, xVar.f257838c) && a2.y.c(this.f257839d, xVar.f257839d) && a2.y.c(this.f257840e, xVar.f257840e) && a2.y.c(this.f257841f, xVar.f257841f) && a2.y.c(this.f257842g, xVar.f257842g) && a2.y.c(this.f257843h, xVar.f257843h);
    }

    public int hashCode() {
        int i16 = a2.y.f778k;
        return (((((((((((((Long.hashCode(this.f257836a) * 31) + Long.hashCode(this.f257837b)) * 31) + Long.hashCode(this.f257838c)) * 31) + Long.hashCode(this.f257839d)) * 31) + Long.hashCode(this.f257840e)) * 31) + Long.hashCode(this.f257841f)) * 31) + Long.hashCode(this.f257842g)) * 31) + Long.hashCode(this.f257843h);
    }
}
