package n6;

/* loaded from: classes12.dex */
public final class j extends k {

    /* renamed from: a, reason: collision with root package name */
    public final d2.c f309083a;

    /* renamed from: b, reason: collision with root package name */
    public final v6.q f309084b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(d2.c painter, v6.q result) {
        super(null);
        kotlin.jvm.internal.o.g(painter, "painter");
        kotlin.jvm.internal.o.g(result, "result");
        this.f309083a = painter;
        this.f309084b = result;
    }

    @Override // n6.k
    public d2.c a() {
        return this.f309083a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return kotlin.jvm.internal.o.b(this.f309083a, jVar.f309083a) && kotlin.jvm.internal.o.b(this.f309084b, jVar.f309084b);
    }

    public int hashCode() {
        return (this.f309083a.hashCode() * 31) + this.f309084b.hashCode();
    }

    public String toString() {
        return "Success(painter=" + this.f309083a + ", result=" + this.f309084b + ')';
    }
}
