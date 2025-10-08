package xl3;

/* loaded from: classes9.dex */
public final class f extends g {

    /* renamed from: a, reason: collision with root package name */
    public final long f424710a;

    /* renamed from: b, reason: collision with root package name */
    public final cm3.i f424711b;

    /* renamed from: c, reason: collision with root package name */
    public final int f424712c;

    public f(long j16, cm3.i iVar, int i16) {
        super(null);
        this.f424710a = j16;
        this.f424711b = iVar;
        this.f424712c = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f424710a == fVar.f424710a && kotlin.jvm.internal.o.b(this.f424711b, fVar.f424711b) && this.f424712c == fVar.f424712c;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.f424710a) * 31;
        cm3.i iVar = this.f424711b;
        return ((iHashCode + (iVar == null ? 0 : iVar.hashCode())) * 31) + Integer.hashCode(this.f424712c);
    }

    public String toString() {
        return "onPlay(id=" + this.f424710a + ", desc=" + this.f424711b + ", state=" + this.f424712c + ')';
    }
}
