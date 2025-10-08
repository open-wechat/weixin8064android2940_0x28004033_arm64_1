package b45;

/* loaded from: classes7.dex */
public class p7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ r7 f12268d;

    public p7(r7 r7Var) {
        this.f12268d = r7Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        r7 r7Var = this.f12268d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = r7Var.f12313b;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        q7 q7Var = r7Var.f12321j;
        if (q7Var != null) {
            q7Var.a(r7Var.f12316e, r7Var.f12317f, r7Var.f12319h, r7Var.f12318g);
        }
    }
}
