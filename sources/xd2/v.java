package xd2;

/* loaded from: classes3.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final long f422770a;

    /* renamed from: b, reason: collision with root package name */
    public final m f422771b;

    public v(long j16, m live) {
        kotlin.jvm.internal.o.g(live, "live");
        this.f422770a = j16;
        this.f422771b = live;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f422770a == vVar.f422770a && kotlin.jvm.internal.o.b(this.f422771b, vVar.f422771b);
    }

    public int hashCode() {
        return (Long.hashCode(this.f422770a) * 31) + this.f422771b.hashCode();
    }

    public String toString() {
        return "PreInHistory(comeInTime=" + this.f422770a + ", live=" + this.f422771b + ')';
    }
}
