package xm2;

/* loaded from: classes14.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f424941d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ double f424942e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f424943f;

    public i(o oVar, double d16, boolean z16) {
        this.f424941d = oVar;
        this.f424942e = d16;
        this.f424943f = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f424941d.w(this.f424942e, this.f424943f, 1);
    }
}
