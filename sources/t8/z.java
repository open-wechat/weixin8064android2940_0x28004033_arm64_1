package t8;

/* loaded from: classes15.dex */
public final class z extends a {

    /* renamed from: c, reason: collision with root package name */
    public final c8.l0 f362259c;

    /* renamed from: d, reason: collision with root package name */
    public final int f362260d;

    /* renamed from: e, reason: collision with root package name */
    public final int f362261e;

    /* renamed from: f, reason: collision with root package name */
    public final int f362262f;

    public z(c8.l0 l0Var, int i16) {
        super(i16);
        this.f362259c = l0Var;
        int iF = l0Var.f();
        this.f362260d = iF;
        this.f362261e = l0Var.j();
        this.f362262f = i16;
        j9.a.e(i16 <= Integer.MAX_VALUE / iF, "LoopingMediaSource contains too many periods");
    }

    @Override // c8.l0
    public int f() {
        return this.f362260d * this.f362262f;
    }

    @Override // c8.l0
    public int j() {
        return this.f362261e * this.f362262f;
    }
}
