package cb5;

/* loaded from: classes5.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f21866d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f21867e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f21868f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ wa5.l f21869g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f21870h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ wa5.l f21871i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f21872m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f21873n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f21874o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(long j16, boolean z16, boolean z17, wa5.l lVar, boolean z18, wa5.l lVar2, boolean z19, boolean z26, boolean z27) {
        super(0);
        this.f21866d = j16;
        this.f21867e = z16;
        this.f21868f = z17;
        this.f21869g = lVar;
        this.f21870h = z18;
        this.f21871i = lVar2;
        this.f21872m = z19;
        this.f21873n = z26;
        this.f21874o = z27;
    }

    @Override // di5.a
    public Object invoke() {
        return "ZoomableEngine. onEnd. velocity=" + wa5.m.e(this.f21866d) + ", longPressExecuted=" + this.f21867e + ", doubleTapExecuted=" + this.f21868f + ", doubleTapPressPoint=" + this.f21869g + ", oneFingerScaleExecuted=" + this.f21870h + ", twoFingerScaleCentroid=" + this.f21871i + ", supportOneFingerScale=" + this.f21872m + ", supportTwoFingerScale=" + this.f21873n + ", supportDrag=" + this.f21874o;
    }
}
