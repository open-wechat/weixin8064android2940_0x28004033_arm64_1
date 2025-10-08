package t8;

/* loaded from: classes13.dex */
public final class k implements l0 {

    /* renamed from: a, reason: collision with root package name */
    public final c0 f362168a;

    /* renamed from: b, reason: collision with root package name */
    public final l0 f362169b;

    /* renamed from: c, reason: collision with root package name */
    public final long f362170c;

    /* renamed from: d, reason: collision with root package name */
    public final long f362171d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f362172e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f362173f;

    public k(c0 c0Var, l0 l0Var, long j16, long j17, boolean z16) {
        this.f362168a = c0Var;
        this.f362169b = l0Var;
        this.f362170c = j16;
        this.f362171d = j17;
        this.f362172e = z16;
    }

    @Override // t8.l0
    public int a(c8.s sVar, e8.g gVar, boolean z16) {
        if (this.f362172e) {
            return -3;
        }
        if (this.f362173f) {
            gVar.f219601d = 4;
            return -4;
        }
        int iA = this.f362169b.a(sVar, gVar, z16);
        long j16 = this.f362171d;
        if (j16 == Long.MIN_VALUE || ((iA != -4 || gVar.f219618g < j16) && !(iA == -3 && this.f362168a.l() == Long.MIN_VALUE))) {
            if (iA == -4 && !gVar.b(4)) {
                gVar.f219618g -= this.f362170c;
            }
            return iA;
        }
        gVar.l();
        gVar.f219601d = 4;
        this.f362173f = true;
        return -4;
    }

    @Override // t8.l0
    public void b() {
        this.f362169b.b();
    }

    @Override // t8.l0
    public void c(long j16) {
        this.f362169b.c(this.f362170c + j16);
    }

    @Override // t8.l0
    public boolean isReady() {
        return this.f362169b.isReady();
    }
}
