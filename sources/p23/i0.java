package p23;

/* loaded from: classes8.dex */
public final class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f323828d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f323829e;

    public i0(r0 r0Var, di5.a aVar) {
        this.f323828d = r0Var;
        this.f323829e = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r0 r0Var = this.f323828d;
        boolean z16 = r0Var.f323895p;
        di5.a aVar = this.f323829e;
        if (z16 || r0Var.f323900u == null) {
            r0Var.f323894o.addLast(aVar);
        } else {
            aVar.invoke();
        }
    }
}
