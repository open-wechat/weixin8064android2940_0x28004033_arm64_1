package r11;

/* loaded from: classes8.dex */
public class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ f0 f341421d;

    public k(f0 f0Var) {
        this.f341421d = f0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        f0 f0Var = this.f341421d;
        for (gt4.c cVar : f0Var.f341402s) {
            f0Var.b(cVar);
        }
        for (gt4.c cVar2 : f0Var.f341403t) {
            f0Var.b(cVar2);
        }
        f0Var.b(f0Var.f341395i);
        f0Var.m(f0Var.f341395i);
        gt4.j jVar = f0Var.f255857e;
        if (jVar == null) {
            return;
        }
        jVar.f255841b = true;
    }
}
