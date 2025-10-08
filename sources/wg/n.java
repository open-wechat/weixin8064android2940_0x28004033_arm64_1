package wg;

/* loaded from: classes11.dex */
public final class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f391863d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f391864e;

    public n(t tVar, boolean z16) {
        this.f391863d = tVar;
        this.f391864e = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f391863d.e(this.f391864e);
    }
}
