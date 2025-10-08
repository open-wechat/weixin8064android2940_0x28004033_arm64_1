package gq;

/* loaded from: classes10.dex */
public final class s implements Runnable {

    /* renamed from: d */
    public int f255257d;

    /* renamed from: e */
    public final /* synthetic */ t f255258e;

    public s(t tVar) {
        this.f255258e = tVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        t tVar = this.f255258e;
        r rVar = new r(tVar.f255261f.getContext());
        rVar.f7684a = this.f255257d;
        tVar.f255260e.startSmoothScroll(rVar);
    }
}
