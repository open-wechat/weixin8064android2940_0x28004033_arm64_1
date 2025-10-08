package r51;

/* loaded from: classes11.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n1 f342100d;

    public e(n1 n1Var) {
        this.f342100d = n1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        n1 n1Var = this.f342100d;
        a3 a3Var = n1Var.Y;
        if (a3Var == null || !n1Var.X) {
            return;
        }
        n1Var.f342200e.getIController().animateTo(a3Var.getLatitude(), n1Var.Y.getLongitude());
    }
}
