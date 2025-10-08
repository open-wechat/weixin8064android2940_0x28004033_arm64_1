package qd5;

/* loaded from: classes15.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f335754d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f335755e;

    public l(m mVar, int i16) {
        this.f335755e = mVar;
        this.f335754d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        Object obj;
        synchronized (this.f335755e.f335759a) {
            obj = (f) m.f335758c.get(this.f335754d);
        }
        if (obj == null || !(obj instanceof a)) {
            return;
        }
        a aVar = (a) obj;
        if (aVar.isCancelled()) {
            return;
        }
        aVar.a();
    }
}
