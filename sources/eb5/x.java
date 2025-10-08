package eb5;

/* loaded from: classes14.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f220364d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f220365e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f220366f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ wa5.v f220367g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f220368h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(a1 a1Var, long j16, long j17, wa5.v vVar, boolean z16) {
        super(0);
        this.f220364d = a1Var;
        this.f220365e = j16;
        this.f220366f = j17;
        this.f220367g = vVar;
        this.f220368h = z16;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f220364d.f220152b + ". fling. running. velocity=" + ((Object) wa5.l.g(this.f220365e)) + ". startUserOffset=" + wa5.m.e(this.f220366f) + ", currentUserOffset=" + wa5.w.c(this.f220367g) + ", continue1=" + this.f220368h;
    }
}
