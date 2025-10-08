package r23;

/* loaded from: classes8.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f341643d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f341644e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f341645f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f341646g;

    public q(s sVar, int i16, String str, String str2) {
        this.f341643d = sVar;
        this.f341644e = i16;
        this.f341645f = str;
        this.f341646g = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        super/*com.tencent.mm.appbrand.commonjni.AppBrandJsBridgeBinding*/.invokeCallbackHandler(this.f341644e, this.f341645f, this.f341646g);
    }
}
