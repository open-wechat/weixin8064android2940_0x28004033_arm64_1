package s72;

/* loaded from: classes13.dex */
public final class f6 implements Comparable {

    /* renamed from: d, reason: collision with root package name */
    public final int f352954d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.f f352955e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f352956f;

    /* renamed from: g, reason: collision with root package name */
    public int f352957g;

    /* renamed from: h, reason: collision with root package name */
    public long f352958h;

    /* renamed from: i, reason: collision with root package name */
    public qp2.j f352959i;

    public f6(int i16, com.tencent.mm.protobuf.f req) {
        kotlin.jvm.internal.o.g(req, "req");
        this.f352954d = i16;
        this.f352955e = req;
        this.f352957g = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_live_polling_minimal_duration, 5);
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        f6 other = (f6) obj;
        kotlin.jvm.internal.o.g(other, "other");
        return kotlin.jvm.internal.o.j(this.f352958h, other.f352958h);
    }

    public String toString() {
        return "Command(cmdId=" + this.f352954d + ", disabled=" + this.f352956f + ", req=" + this.f352955e + ", intervalSec=" + this.f352957g + ", requestTime=" + this.f352958h + ", requestingCgi=" + this.f352959i + ')';
    }
}
