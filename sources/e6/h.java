package e6;

/* loaded from: classes14.dex */
public final class h implements Runnable {

    /* renamed from: d */
    public final k f218944d;

    /* renamed from: e */
    public final ma.a f218945e;

    public h(k kVar, ma.a aVar) {
        this.f218944d = kVar;
        this.f218945e = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f218944d.f218953d != this) {
            return;
        }
        if (k.f218951i.b(this.f218944d, this, k.e(this.f218945e))) {
            k.b(this.f218944d);
        }
    }
}
