package hh1;

/* loaded from: classes5.dex */
public final class a implements j {

    /* renamed from: a, reason: collision with root package name */
    public final String f261597a;

    /* renamed from: b, reason: collision with root package name */
    public long f261598b;

    /* renamed from: c, reason: collision with root package name */
    public long f261599c;

    /* renamed from: d, reason: collision with root package name */
    public long f261600d;

    /* renamed from: e, reason: collision with root package name */
    public long f261601e;

    public a(String talker, long j16, long j17, long j18, long j19) {
        kotlin.jvm.internal.o.g(talker, "talker");
        this.f261597a = talker;
        this.f261598b = j16;
        this.f261599c = j17;
        this.f261600d = j18;
        this.f261601e = j19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.o.b(this.f261597a, aVar.f261597a) && this.f261598b == aVar.f261598b && this.f261599c == aVar.f261599c && this.f261600d == aVar.f261600d && this.f261601e == aVar.f261601e;
    }

    public int hashCode() {
        return (((((((this.f261597a.hashCode() * 31) + Long.hashCode(this.f261598b)) * 31) + Long.hashCode(this.f261599c)) * 31) + Long.hashCode(this.f261600d)) * 31) + Long.hashCode(this.f261601e);
    }

    public String toString() {
        return "RoamConvInfo(talker=" + this.f261597a + ", msgCount=" + this.f261598b + ", msgSize=" + this.f261599c + ", mediaSize=" + this.f261600d + ", lastCreateTime=" + this.f261601e + ')';
    }
}
