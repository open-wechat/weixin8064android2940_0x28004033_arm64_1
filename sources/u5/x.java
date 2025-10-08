package u5;

/* loaded from: classes11.dex */
public class x implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ma.a f369973d;

    /* renamed from: e */
    public final /* synthetic */ e6.m f369974e;

    /* renamed from: f */
    public final /* synthetic */ a0 f369975f;

    public x(a0 a0Var, ma.a aVar, e6.m mVar) {
        this.f369975f = a0Var;
        this.f369973d = aVar;
        this.f369974e = mVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        e6.m mVar = this.f369974e;
        a0 a0Var = this.f369975f;
        try {
            this.f369973d.get();
            t5.a0.c().a(a0.f369901z, String.format("Starting work for %s", a0Var.f369906h.f19744c), new Throwable[0]);
            a0Var.f369919x = a0Var.f369907i.e();
            mVar.k(a0Var.f369919x);
        } catch (Throwable th6) {
            mVar.j(th6);
        }
    }
}
