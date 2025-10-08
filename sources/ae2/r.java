package ae2;

/* loaded from: classes3.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final d f2680a;

    /* renamed from: b, reason: collision with root package name */
    public final n f2681b;

    public r(d error, n nVar) {
        kotlin.jvm.internal.o.g(error, "error");
        this.f2680a = error;
        this.f2681b = nVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.f2680a == rVar.f2680a && kotlin.jvm.internal.o.b(this.f2681b, rVar.f2681b);
    }

    public int hashCode() {
        int iHashCode = this.f2680a.hashCode() * 31;
        n nVar = this.f2681b;
        return iHashCode + (nVar == null ? 0 : nVar.hashCode());
    }

    public String toString() {
        return "LiveSongResourceResult(error=" + this.f2680a + ", resourceInfo=" + this.f2681b + ')';
    }
}
