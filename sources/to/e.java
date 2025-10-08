package to;

/* loaded from: classes14.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ uo.a f366057d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xo.m f366058e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j f366059f;

    public e(j jVar, uo.a aVar, xo.m mVar) {
        this.f366059f = jVar;
        this.f366057d = aVar;
        this.f366058e = mVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f366059f.b(this.f366057d, this.f366058e);
    }
}
