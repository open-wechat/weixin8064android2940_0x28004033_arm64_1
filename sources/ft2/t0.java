package ft2;

/* loaded from: classes10.dex */
public class t0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f233522d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u0 f233523e;

    public t0(u0 u0Var, boolean z16) {
        this.f233523e = u0Var;
        this.f233522d = z16;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        i iVar = this.f233523e.f233525d;
        boolean z16 = this.f233522d;
        if (!iVar.f233431o) {
            iVar.f233433q.f233443d.remove(iVar.f233430n);
        }
        iVar.f233433q.f233443d.size();
        j jVar = iVar.f233433q;
        jVar.f233441b++;
        jVar.h();
        if (z16) {
            iVar.f233433q.f233440a.d(iVar.f233423d, iVar.f233432p, 12288, iVar.f233427h, iVar.f233431o, iVar.f233428i, iVar.f233429m);
            iVar.f233432p = null;
        }
    }
}
