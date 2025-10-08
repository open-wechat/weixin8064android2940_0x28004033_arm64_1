package kq1;

/* loaded from: classes9.dex */
public final /* synthetic */ class a$$b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f293579d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qq1.a f293580e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f293581f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ oq1.d f293582g;

    public /* synthetic */ a$$b(a aVar, qq1.a aVar2, int i16, oq1.d dVar) {
        this.f293579d = aVar;
        this.f293580e = aVar2;
        this.f293581f = i16;
        this.f293582g = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a aVar = this.f293579d;
        aVar.getClass();
        String strB = aVar.f293567m.b(this.f293580e.f338900d, this.f293581f);
        if (ym5.l.e(strB)) {
            return;
        }
        this.f293582g.a(strB);
    }
}
