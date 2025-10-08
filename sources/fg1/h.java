package fg1;

/* loaded from: classes14.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f228999d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f229000e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f229001f;

    public h(d dVar, int i16, int i17) {
        this.f229001f = dVar;
        this.f228999d = i16;
        this.f229000e = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        c.i().k().c();
        this.f229001f.f(this.f228999d, this.f229000e);
    }
}
