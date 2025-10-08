package on3;

/* loaded from: classes10.dex */
public final class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xm3.q f321146d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f321147e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ xm3.p f321148f;

    public t(xm3.q qVar, long j16, xm3.p pVar) {
        this.f321146d = qVar;
        this.f321147e = j16;
        this.f321148f = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xm3.q qVar = this.f321146d;
        if (qVar != null) {
            qVar.a(this.f321147e, this.f321148f);
        }
    }
}
