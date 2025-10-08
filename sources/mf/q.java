package mf;

/* loaded from: classes12.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f304702d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f304703e;

    public q(b0 b0Var, s sVar) {
        this.f304702d = b0Var;
        this.f304703e = sVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b0 b0Var = this.f304702d;
        if (b0Var.f304632j) {
            s sVar = this.f304703e;
            sVar.b(sVar.f304706d);
        }
        b0Var.f304636n = false;
    }
}
