package xp4;

/* loaded from: classes14.dex */
public class j0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ yu0.b f425995d;

    /* renamed from: e */
    public final /* synthetic */ l0 f425996e;

    public j0(l0 l0Var, yu0.b bVar) {
        this.f425996e = l0Var;
        this.f425995d = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        l0 l0Var = this.f425996e;
        l0Var.f426031h = jCurrentTimeMillis;
        p3 p3Var = l0Var.f426027d;
        if (p3Var != null) {
            p3Var.onFinish();
            l0Var.f426027d = null;
        }
        if (x.f426171a.a(l0Var.f426028e) && this.f425995d.f439713b == 2) {
            w wVar = w.f426165a;
            wVar.d(l0Var.f426029f, true, l0Var.f426031h - l0Var.f426030g);
            wVar.c(l0Var.f426029f, true);
        }
    }
}
