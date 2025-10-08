package ae2;

/* loaded from: classes3.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public final String f2691a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2692b;

    /* renamed from: c, reason: collision with root package name */
    public final String f2693c;

    /* renamed from: d, reason: collision with root package name */
    public final int f2694d;

    public x(String uId, String songId, String songUid, int i16) {
        kotlin.jvm.internal.o.g(uId, "uId");
        kotlin.jvm.internal.o.g(songId, "songId");
        kotlin.jvm.internal.o.g(songUid, "songUid");
        this.f2691a = uId;
        this.f2692b = songId;
        this.f2693c = songUid;
        this.f2694d = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return kotlin.jvm.internal.o.b(this.f2691a, xVar.f2691a) && kotlin.jvm.internal.o.b(this.f2692b, xVar.f2692b) && kotlin.jvm.internal.o.b(this.f2693c, xVar.f2693c) && this.f2694d == xVar.f2694d;
    }

    public int hashCode() {
        return (((((this.f2691a.hashCode() * 31) + this.f2692b.hashCode()) * 31) + this.f2693c.hashCode()) * 31) + Integer.hashCode(this.f2694d);
    }

    public String toString() {
        return "SEISongData(uId=" + this.f2691a + ", songId=" + this.f2692b + ", songUid=" + this.f2693c + ", os=" + this.f2694d + ')';
    }
}
