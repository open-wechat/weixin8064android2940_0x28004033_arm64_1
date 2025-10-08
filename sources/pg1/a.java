package pg1;

/* loaded from: classes7.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f326979d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f326980e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f326981f;

    public a(d dVar, int i16, Object obj) {
        this.f326981f = dVar;
        this.f326979d = i16;
        this.f326980e = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        d dVar = this.f326981f;
        dVar.f326985a.add(new c(dVar, this.f326979d, this.f326980e));
    }
}
