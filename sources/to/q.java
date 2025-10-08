package to;

/* loaded from: classes14.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ uo.a f366093d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f366094e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t f366095f;

    public q(t tVar, uo.a aVar, s sVar) {
        this.f366095f = tVar;
        this.f366093d = aVar;
        this.f366094e = sVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        vo.d dVar = this.f366095f.f366101c;
        uo.a aVar = this.f366093d;
        t.a(dVar, aVar);
        s sVar = this.f366094e;
        if (sVar != null) {
            sVar.a(aVar);
        }
    }
}
