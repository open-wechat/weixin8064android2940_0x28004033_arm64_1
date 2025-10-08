package hi2;

/* loaded from: classes2.dex */
public final class t implements x {

    /* renamed from: a, reason: collision with root package name */
    public final e1 f261882a;

    /* renamed from: b, reason: collision with root package name */
    public final z f261883b;

    public t(e1 data, z zVar, int i16, kotlin.jvm.internal.i iVar) {
        zVar = (i16 & 2) != 0 ? null : zVar;
        kotlin.jvm.internal.o.g(data, "data");
        this.f261882a = data;
        this.f261883b = zVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return kotlin.jvm.internal.o.b(this.f261882a, tVar.f261882a) && kotlin.jvm.internal.o.b(this.f261883b, tVar.f261883b);
    }

    public int hashCode() {
        int iHashCode = this.f261882a.hashCode() * 31;
        z zVar = this.f261883b;
        return iHashCode + (zVar == null ? 0 : zVar.hashCode());
    }

    public String toString() {
        return "LoadMoreEvent(data=" + this.f261882a + ", key=" + this.f261883b + ')';
    }
}
