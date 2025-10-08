package un5;

/* loaded from: classes14.dex */
public class a0 implements rn5.n {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rn5.n f374441d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b0 f374442e;

    public a0(b0 b0Var, rn5.n nVar) {
        this.f374442e = b0Var;
        this.f374441d = nVar;
    }

    @Override // rn5.n
    public void d(long j16) {
        b0 b0Var = this.f374442e;
        if (b0Var.f374444h == Thread.currentThread()) {
            this.f374441d.d(j16);
        } else {
            b0Var.f374445i.f374448e.d(new z(this, j16));
        }
    }
}
