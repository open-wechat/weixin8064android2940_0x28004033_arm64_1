package rg;

/* loaded from: classes11.dex */
public final class v0 extends yg.o2 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w0 f345414e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w0 f345415f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(w0 w0Var, w0 w0Var2) {
        super(w0Var, w0Var2);
        this.f345414e = w0Var;
        this.f345415f = w0Var2;
    }

    @Override // yg.o2
    public yg.d3 a() {
        w0 w0Var = new w0(this.f345415f.f345419j);
        p1 p1Var = t1.f345397i;
        yg.d3 end = this.f436475b;
        kotlin.jvm.internal.o.f(end, "end");
        p1Var.a(this.f345414e, (t1) end, w0Var);
        return w0Var;
    }
}
