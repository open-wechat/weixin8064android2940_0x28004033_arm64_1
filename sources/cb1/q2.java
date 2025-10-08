package cb1;

/* loaded from: classes8.dex */
public class q2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ l2 f21651d;

    public q2(l2 l2Var) {
        this.f21651d = l2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("mountliTest", "dismiss", null);
        l2 l2Var = this.f21651d;
        l2Var.f21605o.f21662d.remove(l2Var);
    }
}
