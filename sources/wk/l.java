package wk;

/* loaded from: classes13.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f392585d;

    public l(n nVar) {
        this.f392585d = nVar;
    }

    @Override // java.lang.Runnable
    public void run() throws IllegalStateException {
        n nVar = this.f392585d;
        nVar.f392588a.h();
        a aVar = nVar.f392588a.f392650e;
        if (aVar != null) {
            aVar.a();
        }
    }
}
