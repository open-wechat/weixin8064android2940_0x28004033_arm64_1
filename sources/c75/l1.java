package c75;

/* loaded from: classes9.dex */
public final class l1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f20399d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s0 f20400e;

    public l1(v0 v0Var, s0 s0Var) {
        this.f20399d = v0Var;
        this.f20400e = s0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s0 s0Var = this.f20400e;
        int measuredWidth = s0Var.itemView.getMeasuredWidth();
        v0 v0Var = this.f20399d;
        v0Var.f20452b = measuredWidth;
        v0Var.f20453c = s0Var.itemView.getMeasuredHeight();
    }
}
