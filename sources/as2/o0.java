package as2;

/* loaded from: classes7.dex */
public final class o0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f8975d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yr2.c f8976e;

    public o0(l1 l1Var, yr2.c cVar) {
        this.f8975d = l1Var;
        this.f8976e = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException {
        this.f8975d.g(this.f8976e, true);
    }
}
