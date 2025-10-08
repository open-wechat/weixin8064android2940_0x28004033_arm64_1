package sf2;

/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final long f355263a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f355264b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f355265c;

    /* renamed from: d, reason: collision with root package name */
    public Long f355266d;

    /* renamed from: e, reason: collision with root package name */
    public Long f355267e;

    public b(long j16, boolean z16, boolean z17, Long l16, Long l17, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 2) != 0 ? false : z16;
        z17 = (i16 & 4) != 0 ? false : z17;
        l16 = (i16 & 8) != 0 ? null : l16;
        l17 = (i16 & 16) != 0 ? null : l17;
        this.f355263a = j16;
        this.f355264b = z16;
        this.f355265c = z17;
        this.f355266d = l16;
        this.f355267e = l17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f355263a == bVar.f355263a && this.f355264b == bVar.f355264b && this.f355265c == bVar.f355265c && kotlin.jvm.internal.o.b(this.f355266d, bVar.f355266d) && kotlin.jvm.internal.o.b(this.f355267e, bVar.f355267e);
    }

    public int hashCode() {
        int iHashCode = ((((Long.hashCode(this.f355263a) * 31) + Boolean.hashCode(this.f355264b)) * 31) + Boolean.hashCode(this.f355265c)) * 31;
        Long l16 = this.f355266d;
        int iHashCode2 = (iHashCode + (l16 == null ? 0 : l16.hashCode())) * 31;
        Long l17 = this.f355267e;
        return iHashCode2 + (l17 != null ? l17.hashCode() : 0);
    }

    public String toString() {
        return "AdCardState(adFeedId=" + this.f355263a + ", isClosed=" + this.f355264b + ", isHide=" + this.f355265c + ", startPlayOffsetMs=" + this.f355266d + ", countDownLastTimeMs=" + this.f355267e + ')';
    }
}
