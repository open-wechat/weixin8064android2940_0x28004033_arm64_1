package wk;

/* loaded from: classes13.dex */
public class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n f392583d;

    public k(n nVar) {
        this.f392583d = nVar;
    }

    @Override // java.lang.Runnable
    public void run() throws IllegalStateException {
        n nVar = this.f392583d;
        nVar.f392588a.h();
        a aVar = nVar.f392588a.f392650e;
        if (aVar != null) {
            aVar.a();
        }
    }
}
