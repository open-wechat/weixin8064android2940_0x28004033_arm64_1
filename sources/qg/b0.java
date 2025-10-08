package qg;

/* loaded from: classes11.dex */
public class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f336600d;

    public b0(g0 g0Var) {
        this.f336600d = g0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        g0 g0Var = this.f336600d;
        if (g0Var.f336635a && g0Var.f336636b) {
            m mVar = g0Var.f336638d;
            if (a0.l(mVar.f336660f.f336603a).exists()) {
                t tVar = mVar.f336659e;
                tVar.f336685f.post(new q(tVar, s.RequestConsuming));
            }
        }
        g0 g0Var2 = this.f336600d;
        g0Var2.f336640f = false;
        g0Var2.f336640f = false;
        g0Var2.f336639e.postDelayed(new b0(g0Var2), 21600000L);
    }
}
