package jj0;

/* loaded from: classes7.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f280365d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sj0.a f280366e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ oj0.h f280367f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c f280368g;

    public e(g gVar, sj0.a aVar, oj0.h hVar, c cVar) {
        this.f280365d = gVar;
        this.f280366e = aVar;
        this.f280367f = hVar;
        this.f280368g = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f280365d.b(this.f280366e, this.f280367f, new d(this.f280368g));
    }
}
