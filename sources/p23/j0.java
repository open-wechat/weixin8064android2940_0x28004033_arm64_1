package p23;

/* loaded from: classes8.dex */
public final class j0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f323836d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f323837e;

    public j0(r0 r0Var, di5.a aVar) {
        this.f323836d = r0Var;
        this.f323837e = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r0 r0Var = this.f323836d;
        r0Var.f323895p = false;
        this.f323837e.invoke();
        while (!r0Var.f323895p && (!r0Var.f323894o.isEmpty())) {
            ((di5.a) r0Var.f323894o.removeFirst()).invoke();
        }
    }
}
