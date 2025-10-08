package x1;

/* loaded from: classes12.dex */
public final class c implements i3.f {

    /* renamed from: d, reason: collision with root package name */
    public b f419335d = m.f419343a;

    /* renamed from: e, reason: collision with root package name */
    public k f419336e;

    @Override // i3.f
    public long A(long j16) {
        return i3.e.e(this, j16);
    }

    @Override // i3.f
    public long D(float f16) {
        return i3.e.f(this, f16);
    }

    @Override // i3.f
    public int J(float f16) {
        return i3.e.a(this, f16);
    }

    @Override // i3.f
    public float M(long j16) {
        return i3.e.d(this, j16);
    }

    @Override // i3.f
    public float Q(float f16) {
        return f16 * getDensity();
    }

    public final long a() {
        return this.f419335d.a();
    }

    public final k b(di5.l block) {
        kotlin.jvm.internal.o.g(block, "block");
        k kVar = new k(block);
        this.f419336e = kVar;
        return kVar;
    }

    @Override // i3.f
    public long d(long j16) {
        return i3.e.c(this, j16);
    }

    @Override // i3.f
    public float getDensity() {
        return this.f419335d.getDensity().getDensity();
    }

    @Override // i3.f
    public float getFontScale() {
        return this.f419335d.getDensity().getFontScale();
    }

    @Override // i3.f
    public float r(int i16) {
        return i16 / getDensity();
    }

    @Override // i3.f
    public float s(float f16) {
        return f16 / getDensity();
    }
}
