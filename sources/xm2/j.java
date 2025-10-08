package xm2;

/* loaded from: classes14.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f424975d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ double f424976e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f424977f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f424978g;

    public j(o oVar, double d16, boolean z16, int i16) {
        this.f424975d = oVar;
        this.f424976e = d16;
        this.f424977f = z16;
        this.f424978g = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        super/*com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy*/.w(this.f424976e, this.f424977f, this.f424978g);
    }
}
