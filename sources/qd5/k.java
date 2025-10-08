package qd5;

/* loaded from: classes15.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f335752d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f335753e;

    public k(m mVar, int i16) {
        this.f335753e = mVar;
        this.f335752d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f335753e.f335759a) {
            f fVar = (f) m.f335758c.get(this.f335752d);
            if (fVar != null) {
                fVar.f();
            }
        }
    }
}
