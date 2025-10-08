package wg;

/* loaded from: classes11.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f391868d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f391869e;

    public q(t tVar, int i16) {
        this.f391868d = tVar;
        this.f391869e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f391868d.i(this.f391869e);
    }
}
