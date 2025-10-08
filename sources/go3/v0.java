package go3;

/* loaded from: classes7.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f255056d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f255057e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(di5.a aVar, long j16) {
        super(0);
        this.f255056d = aVar;
        this.f255057e = j16;
    }

    @Override // di5.a
    public Object invoke() {
        di5.a aVar = this.f255056d;
        if (aVar != null) {
            aVar.invoke();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanCameraErrorHelper", "checkShowCameraOpenFailView doShow: " + this.f255057e, null);
        w0.a(u0.f255049g, System.currentTimeMillis());
        return oh5.f0.f319900a;
    }
}
