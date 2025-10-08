package r23;

/* loaded from: classes8.dex */
public final class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f341647d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f341648e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f341649f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f341650g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f341651h;

    public r(s sVar, String str, String str2, int i16, String str3) {
        this.f341647d = sVar;
        this.f341648e = str;
        this.f341649f = str2;
        this.f341650g = i16;
        this.f341651h = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        super/*com.tencent.mm.appbrand.commonjni.AppBrandJsBridgeBinding*/.subscribeHandler(this.f341648e, this.f341649f, this.f341650g, this.f341651h);
    }
}
