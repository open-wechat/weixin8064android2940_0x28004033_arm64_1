package df4;

/* loaded from: classes10.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f210995d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f210996e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f210997f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f210998g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c65.b f210999h;

    public k(n nVar, String str, String str2, int i16, c65.b bVar) {
        this.f210995d = nVar;
        this.f210996e = str;
        this.f210997f = str2;
        this.f210998g = i16;
        this.f210999h = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f210995d.A3(this.f210996e, this.f210997f, this.f210998g, this.f210999h);
    }
}
