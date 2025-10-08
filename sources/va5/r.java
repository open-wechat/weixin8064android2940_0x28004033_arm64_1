package va5;

/* loaded from: classes14.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final long f380728a;

    /* renamed from: b, reason: collision with root package name */
    public final wa5.e f380729b;

    /* renamed from: c, reason: collision with root package name */
    public final int f380730c;

    /* renamed from: d, reason: collision with root package name */
    public final p f380731d;

    /* renamed from: e, reason: collision with root package name */
    public final int f380732e;

    /* renamed from: f, reason: collision with root package name */
    public final int f380733f;

    /* renamed from: g, reason: collision with root package name */
    public final int f380734g;

    public r(long j16, wa5.e srcRect, int i16, p pVar, int i17, int i18, int i19, kotlin.jvm.internal.i iVar) {
        kotlin.jvm.internal.o.g(srcRect, "srcRect");
        this.f380728a = j16;
        this.f380729b = srcRect;
        this.f380730c = i16;
        this.f380731d = pVar;
        this.f380732e = i17;
        this.f380733f = i18;
        this.f380734g = i19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        long j16 = rVar.f380728a;
        int i16 = wa5.c.f390231c;
        return ((this.f380728a > j16 ? 1 : (this.f380728a == j16 ? 0 : -1)) == 0) && kotlin.jvm.internal.o.b(this.f380729b, rVar.f380729b) && this.f380730c == rVar.f380730c && kotlin.jvm.internal.o.b(this.f380731d, rVar.f380731d) && this.f380732e == rVar.f380732e && this.f380733f == rVar.f380733f && this.f380734g == rVar.f380734g;
    }

    public int hashCode() {
        int i16 = wa5.c.f390231c;
        int iHashCode = ((((Long.hashCode(this.f380728a) * 31) + this.f380729b.hashCode()) * 31) + Integer.hashCode(this.f380730c)) * 31;
        p pVar = this.f380731d;
        return ((((((iHashCode + (pVar == null ? 0 : pVar.hashCode())) * 31) + Integer.hashCode(this.f380732e)) * 31) + Integer.hashCode(this.f380733f)) * 31) + Integer.hashCode(this.f380734g);
    }

    public String toString() {
        return "TileSnapshot(coordinate=" + ((Object) wa5.c.b(this.f380728a)) + ", srcRect=" + this.f380729b + ", sampleSize=" + this.f380730c + ", tileImage=" + this.f380731d + ", state=" + this.f380732e + ", from=" + this.f380733f + ", alpha=" + this.f380734g + ')';
    }
}
