package v4;

/* loaded from: classes11.dex */
public class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f378116d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k0 f378117e;

    public c0(k0 k0Var, l0 l0Var) {
        this.f378117e = k0Var;
        this.f378116d = l0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        n nVar = (n) this.f378117e.f378163a.f7380g.remove(((m0) this.f378116d).a());
        if (nVar != null) {
            ((m0) nVar.f378171g).a().unlinkToDeath(nVar, 0);
        }
    }
}
