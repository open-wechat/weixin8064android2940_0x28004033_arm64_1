package ne;

/* loaded from: classes8.dex */
public final class d2 implements ji5.h {

    /* renamed from: d, reason: collision with root package name */
    public final c2 f310539d;

    /* renamed from: e, reason: collision with root package name */
    public final c2 f310540e;

    public d2(c2 c2Var, c2 c2Var2, kotlin.jvm.internal.i iVar) {
        this.f310539d = c2Var;
        this.f310540e = c2Var2;
    }

    @Override // ji5.h
    public boolean e(Comparable comparable) {
        return ji5.g.a(this, (c2) comparable);
    }

    @Override // ji5.h
    public Comparable g() {
        return this.f310539d;
    }

    @Override // ji5.h
    public Comparable h() {
        return this.f310540e;
    }

    @Override // ji5.h
    public boolean isEmpty() {
        return ((c2) h()).compareTo(g()) > 0;
    }
}
