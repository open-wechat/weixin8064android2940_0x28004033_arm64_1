package wg;

/* loaded from: classes11.dex */
public final class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f391859d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f391860e;

    public l(t tVar, long j16) {
        this.f391859d = tVar;
        this.f391860e = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f391859d.d(this.f391860e);
    }
}
