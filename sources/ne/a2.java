package ne;

/* loaded from: classes8.dex */
public final class a2 implements ji5.h {

    /* renamed from: d, reason: collision with root package name */
    public final z1 f310516d;

    /* renamed from: e, reason: collision with root package name */
    public final z1 f310517e;

    public a2(z1 z1Var, z1 z1Var2, kotlin.jvm.internal.i iVar) {
        this.f310516d = z1Var;
        this.f310517e = z1Var2;
    }

    @Override // ji5.h
    public boolean e(Comparable comparable) {
        return ji5.g.a(this, (z1) comparable);
    }

    @Override // ji5.h
    public Comparable g() {
        return this.f310516d;
    }

    @Override // ji5.h
    public Comparable h() {
        return this.f310517e;
    }

    @Override // ji5.h
    public boolean isEmpty() {
        return ((z1) h()).compareTo(g()) > 0;
    }
}
