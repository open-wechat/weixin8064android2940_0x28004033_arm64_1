package e65;

/* loaded from: classes8.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a65.a f219424d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f219425e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f219426f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q f219427g;

    public l(q qVar, a65.a aVar, Object obj, boolean z16) {
        this.f219427g = qVar;
        this.f219424d = aVar;
        this.f219425e = obj;
        this.f219426f = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f219427g.f219453t.a(this.f219424d, this.f219425e, this.f219426f);
    }
}
