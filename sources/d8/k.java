package d8;

/* loaded from: classes15.dex */
public class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e8.f f208763d;

    /* renamed from: e */
    public final /* synthetic */ m f208764e;

    public k(m mVar, e8.f fVar) {
        this.f208764e = mVar;
        this.f208763d = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f208763d) {
        }
        this.f208764e.f208768b.g(this.f208763d);
    }
}
