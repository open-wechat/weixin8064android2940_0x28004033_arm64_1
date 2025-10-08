package pl3;

/* loaded from: classes.dex */
public final class f0 extends pb3.a {

    /* renamed from: d, reason: collision with root package name */
    public final int f328192d;

    /* renamed from: e, reason: collision with root package name */
    public final c f328193e;

    public f0(int i16, c item) {
        kotlin.jvm.internal.o.g(item, "item");
        this.f328192d = i16;
        this.f328193e = item;
    }

    @Override // pb3.d
    public boolean N(Object obj) {
        f0 other = (f0) obj;
        kotlin.jvm.internal.o.g(other, "other");
        c cVar = this.f328193e;
        long j16 = cVar.f328167b;
        c cVar2 = other.f328193e;
        return j16 == cVar2.f328167b && cVar.f328168c.hashCode() == cVar2.f328168c.hashCode();
    }

    @Override // pb3.a
    public Object clone() {
        return super.clone();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        f0 other = (f0) obj;
        kotlin.jvm.internal.o.g(other, "other");
        return kotlin.jvm.internal.o.i(other.f328192d, this.f328192d);
    }

    @Override // pb3.d
    public String v() {
        StringBuilder sb6 = new StringBuilder();
        c cVar = this.f328193e;
        sb6.append(cVar.f328167b);
        sb6.append('_');
        sb6.append(cVar.f328168c.hashCode());
        return sb6.toString();
    }
}
