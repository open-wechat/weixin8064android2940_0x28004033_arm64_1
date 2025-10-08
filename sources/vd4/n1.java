package vd4;

/* loaded from: classes12.dex */
public final class n1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f381059d;

    public n1(p1 p1Var) {
        this.f381059d = p1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c0 c0Var;
        int i16 = vn.v1.f384934b.f384772e;
        p1 p1Var = this.f381059d;
        if (i16 == 0 || p1Var.f381087a) {
            pd4.a aVar = p1Var.f381089c;
            boolean z16 = true;
            if (aVar != null) {
                if (!(aVar != null ? ((rd4.a) aVar).f344459a : true)) {
                    z16 = false;
                }
            }
            x1 x1Var = p1Var.f381093g;
            if (x1Var == null || (c0Var = x1Var.f381147b) == null) {
                return;
            }
            p1.a(p1Var, c0Var, z16);
        }
    }
}
