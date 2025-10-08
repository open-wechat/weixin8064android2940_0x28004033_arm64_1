package eb5;

/* loaded from: classes14.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f220355d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f220356e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ wa5.n f220357f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f220358g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(a1 a1Var, long j16, wa5.n nVar, long j17) {
        super(0);
        this.f220355d = a1Var;
        this.f220356e = j16;
        this.f220357f = nVar;
        this.f220358g = j17;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f220355d.f220152b + ". fling. start. startUserOffset=" + wa5.m.e(this.f220356e) + ", userOffsetBounds=" + wa5.o.e(this.f220357f) + ", velocity=" + wa5.m.e(this.f220358g);
    }
}
