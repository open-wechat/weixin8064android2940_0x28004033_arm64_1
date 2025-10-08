package fq0;

/* loaded from: classes12.dex */
public final class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f232809d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ eq0.b f232810e;

    public z(a0 a0Var, eq0.b bVar) {
        this.f232809d = a0Var;
        this.f232810e = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a0 a0Var = this.f232809d;
        if (a0Var.getRecommendTitleView().isAttachedToWindow()) {
            a0Var.W(this.f232810e);
        }
    }
}
