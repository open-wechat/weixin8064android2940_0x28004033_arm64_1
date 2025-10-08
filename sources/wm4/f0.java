package wm4;

/* loaded from: classes.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f393752d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f393753e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f393754f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(long j16, long j17, di5.a aVar) {
        super(0);
        this.f393752d = j16;
        this.f393753e = j17;
        this.f393754f = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLive.FallingGiftEffect", "#glThread overDelay=" + ((System.currentTimeMillis() - this.f393752d) - this.f393753e), null);
        this.f393754f.invoke();
        return oh5.f0.f319900a;
    }
}
