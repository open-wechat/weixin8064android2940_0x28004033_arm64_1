package wg;

/* loaded from: classes11.dex */
public final class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f391866d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f391867e;

    public p(t tVar, int i16) {
        this.f391866d = tVar;
        this.f391867e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f391866d.g(this.f391867e);
    }
}
