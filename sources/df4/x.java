package df4;

/* loaded from: classes6.dex */
public class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ af4.n f211070d;

    public x(y yVar, af4.n nVar) {
        this.f211070d = nVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        af4.o oVar = this.f211070d.f2919d;
        if (oVar != null) {
            oVar.a(3, -1, "DirectRecharge productInfo is invalid.");
        }
    }
}
