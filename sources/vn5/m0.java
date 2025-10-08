package vn5;

/* loaded from: classes14.dex */
public class m0 implements tn5.a {

    /* renamed from: d, reason: collision with root package name */
    public final tn5.a f385155d;

    /* renamed from: e, reason: collision with root package name */
    public final rn5.p f385156e;

    /* renamed from: f, reason: collision with root package name */
    public final long f385157f;

    public m0(tn5.a aVar, rn5.p pVar, long j16) {
        this.f385155d = aVar;
        this.f385156e = pVar;
        this.f385157f = j16;
    }

    @Override // tn5.a
    public void call() throws InterruptedException {
        rn5.p pVar = this.f385156e;
        if (pVar.b()) {
            return;
        }
        long jA = this.f385157f - pVar.a();
        if (jA > 0) {
            try {
                Thread.sleep(jA);
            } catch (InterruptedException e16) {
                Thread.currentThread().interrupt();
                if (e16 instanceof RuntimeException) {
                    throw ((RuntimeException) e16);
                }
                if (!(e16 instanceof Error)) {
                    throw new RuntimeException(e16);
                }
                throw ((Error) e16);
            }
        }
        if (pVar.b()) {
            return;
        }
        this.f385155d.call();
    }
}
