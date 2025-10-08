package wm4;

/* loaded from: classes.dex */
public final class u1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f393935d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f393936e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f393937f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(long j16, long j17, di5.a aVar) {
        super(0);
        this.f393935d = j16;
        this.f393936e = j17;
        this.f393937f = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePkGiftEffect", "#glThread overDelay=" + ((System.currentTimeMillis() - this.f393935d) - this.f393936e), null);
        this.f393937f.invoke();
        return oh5.f0.f319900a;
    }
}
