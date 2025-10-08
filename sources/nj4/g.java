package nj4;

/* loaded from: classes6.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ we.a f311885d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f311886e;

    public g(n nVar, we.a aVar) {
        this.f311886e = nVar;
        this.f311885d = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        n nVar = this.f311886e;
        nVar.getClass();
        nVar.setWebViewClientProxy(new k(nVar, this.f311885d));
    }
}
