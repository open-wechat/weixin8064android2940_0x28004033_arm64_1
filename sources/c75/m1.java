package c75;

/* loaded from: classes9.dex */
public final class m1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f20404d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s0 f20405e;

    public m1(v0 v0Var, s0 s0Var) {
        this.f20404d = v0Var;
        this.f20405e = s0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s0 s0Var = this.f20405e;
        int measuredWidth = s0Var.itemView.getMeasuredWidth();
        v0 v0Var = this.f20404d;
        v0Var.f20452b = measuredWidth;
        v0Var.f20453c = s0Var.itemView.getMeasuredHeight();
    }
}
