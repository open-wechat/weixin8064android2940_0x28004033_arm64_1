package ag1;

/* loaded from: classes12.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public final z f3132a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f3133b;

    /* renamed from: c, reason: collision with root package name */
    public final long f3134c;

    public y(z zVar, Object obj, long j16) {
        this.f3132a = zVar;
        this.f3133b = obj;
        this.f3134c = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return kotlin.jvm.internal.o.b(this.f3132a, yVar.f3132a) && kotlin.jvm.internal.o.b(this.f3133b, yVar.f3133b) && this.f3134c == yVar.f3134c;
    }

    public int hashCode() {
        z zVar = this.f3132a;
        int iHashCode = (zVar == null ? 0 : zVar.hashCode()) * 31;
        Object obj = this.f3133b;
        return ((iHashCode + (obj != null ? obj.hashCode() : 0)) * 31) + Long.hashCode(this.f3134c);
    }

    public String toString() {
        return "FlowData(runnbale=" + this.f3132a + ", obj=" + this.f3133b + ", size=" + this.f3134c + ')';
    }
}
