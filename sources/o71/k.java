package o71;

/* loaded from: classes14.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f317030d;

    public k(x xVar) {
        this.f317030d = xVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f317030d) {
            this.f317030d.O();
            this.f317030d.notifyAll();
        }
    }
}
