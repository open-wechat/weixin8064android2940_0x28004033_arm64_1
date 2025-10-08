package qb2;

/* loaded from: classes13.dex */
public final class x8 implements Comparable {

    /* renamed from: d, reason: collision with root package name */
    public final int f335114d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.f f335115e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f335116f;

    /* renamed from: g, reason: collision with root package name */
    public int f335117g;

    /* renamed from: h, reason: collision with root package name */
    public long f335118h;

    /* renamed from: i, reason: collision with root package name */
    public qp2.j f335119i;

    public x8(int i16, com.tencent.mm.protobuf.f req) {
        kotlin.jvm.internal.o.g(req, "req");
        this.f335114d = i16;
        this.f335115e = req;
        this.f335117g = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_live_polling_minimal_duration, 5);
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        x8 other = (x8) obj;
        kotlin.jvm.internal.o.g(other, "other");
        return kotlin.jvm.internal.o.j(this.f335118h, other.f335118h);
    }

    public String toString() {
        return "Command(cmdId=" + this.f335114d + ", disabled=" + this.f335116f + ", req=" + this.f335115e + ", intervalSec=" + this.f335117g + ", requestTime=" + this.f335118h + ", requestingCgi=" + this.f335119i + ')';
    }
}
