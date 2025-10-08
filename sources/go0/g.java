package go0;

/* loaded from: classes15.dex */
public class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Boolean f254765d;

    /* renamed from: e */
    public final /* synthetic */ c f254766e;

    public g(c cVar, Boolean bool) {
        this.f254766e = cVar;
        this.f254765d = bool;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f254766e.f254741c) {
            c.b(this.f254766e, this.f254765d);
        }
    }
}
