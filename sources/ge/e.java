package ge;

/* loaded from: classes8.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f237649d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f237650e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f237651f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f237652g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f237653h;

    public e(g gVar, boolean z16, boolean z17, String str, boolean z18) {
        this.f237649d = gVar;
        this.f237650e = z16;
        this.f237651f = z17;
        this.f237652g = str;
        this.f237653h = z18;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f237649d.tuningRtContentView(this.f237650e, this.f237651f, this.f237652g, this.f237653h);
    }
}
