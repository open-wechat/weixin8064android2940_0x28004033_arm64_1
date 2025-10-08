package ae2;

/* loaded from: classes9.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final String f2666a;

    /* renamed from: b, reason: collision with root package name */
    public final w f2667b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f2668c;

    /* renamed from: d, reason: collision with root package name */
    public final u f2669d;

    /* renamed from: e, reason: collision with root package name */
    public final int f2670e;

    public n(String songMid, w qrcRes, boolean z16, u uVar, int i16) {
        kotlin.jvm.internal.o.g(songMid, "songMid");
        kotlin.jvm.internal.o.g(qrcRes, "qrcRes");
        this.f2666a = songMid;
        this.f2667b = qrcRes;
        this.f2668c = z16;
        this.f2669d = uVar;
        this.f2670e = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return kotlin.jvm.internal.o.b(this.f2666a, nVar.f2666a) && kotlin.jvm.internal.o.b(this.f2667b, nVar.f2667b) && this.f2668c == nVar.f2668c && kotlin.jvm.internal.o.b(this.f2669d, nVar.f2669d) && this.f2670e == nVar.f2670e;
    }

    public int hashCode() {
        int iHashCode = ((((this.f2666a.hashCode() * 31) + this.f2667b.hashCode()) * 31) + Boolean.hashCode(this.f2668c)) * 31;
        u uVar = this.f2669d;
        return ((iHashCode + (uVar == null ? 0 : uVar.hashCode())) * 31) + Integer.hashCode(this.f2670e);
    }

    public String toString() {
        return "LiveSongBaseResourceInfo(songMid=" + this.f2666a + ", qrcRes=" + this.f2667b + ", hasNote=" + this.f2668c + ", noteRes=" + this.f2669d + ", songDuration=" + this.f2670e + ')';
    }
}
