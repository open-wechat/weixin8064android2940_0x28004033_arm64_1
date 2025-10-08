package ma1;

/* loaded from: classes8.dex */
public class h implements de5.h {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f303674d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ na1.c f303675e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f303676f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i f303677g;

    public h(i iVar, int i16, na1.c cVar, String str) {
        this.f303677g = iVar;
        this.f303674d = i16;
        this.f303675e = cVar;
        this.f303676f = str;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "MicroMsg.NodeJavaBroker~CMD~" + this.f303675e.a();
    }

    @Override // java.lang.Runnable
    public void run() {
        i iVar = this.f303677g;
        na1.d dVar = new na1.d(iVar.f303678a, this.f303674d, iVar);
        String str = this.f303676f;
        na1.c cVar = this.f303675e;
        cVar.getClass();
        try {
            cVar.b(new lf0.g(str), dVar);
        } catch (lf0.f unused) {
            dVar.b(2);
        }
    }
}
