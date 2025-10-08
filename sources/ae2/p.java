package ae2;

/* loaded from: classes9.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final c f2674a;

    /* renamed from: b, reason: collision with root package name */
    public final rw.a f2675b;

    /* renamed from: c, reason: collision with root package name */
    public final o f2676c;

    public p(c error, rw.a aVar, o oVar) {
        kotlin.jvm.internal.o.g(error, "error");
        this.f2674a = error;
        this.f2675b = aVar;
        this.f2676c = oVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f2674a == pVar.f2674a && kotlin.jvm.internal.o.b(this.f2675b, pVar.f2675b) && kotlin.jvm.internal.o.b(this.f2676c, pVar.f2676c);
    }

    public int hashCode() {
        int iHashCode = this.f2674a.hashCode() * 31;
        rw.a aVar = this.f2675b;
        int iHashCode2 = (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 31;
        o oVar = this.f2676c;
        return iHashCode2 + (oVar != null ? oVar.hashCode() : 0);
    }

    public String toString() {
        return "LiveSongMusicResourceResult(error=" + this.f2674a + ", resultParams=" + this.f2675b + ", musicResourceInfo=" + this.f2676c + ')';
    }
}
