package vd4;

/* loaded from: classes12.dex */
public final class j1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f381037d;

    public j1(p1 p1Var) {
        this.f381037d = p1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x1 x1Var;
        c0 c0Var;
        p1 p1Var = this.f381037d;
        pd4.a aVar = p1Var.f381089c;
        if (aVar == null || (x1Var = p1Var.f381093g) == null || (c0Var = x1Var.f381147b) == null) {
            return;
        }
        p1.a(p1Var, c0Var, aVar != null ? ((rd4.a) aVar).f344459a : true);
    }
}
