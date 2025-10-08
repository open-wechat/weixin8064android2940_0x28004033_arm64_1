package ao0;

/* loaded from: classes6.dex */
public final class h0 extends r {

    /* renamed from: g, reason: collision with root package name */
    public final float f8199g;

    public h0(float f16, float f17, float f18) {
        super(f16, f18);
        this.f8199g = f17;
    }

    @Override // ao0.r
    public void a(float f16) {
        this.f8225c *= f16;
    }

    @Override // ao0.r
    public float b(float f16, float f17, float f18) {
        return (this.f8199g / f16) * f18;
    }

    @Override // ao0.r
    public boolean c() {
        float f16 = this.f8225c;
        float f17 = this.f8199g;
        float f18 = f16 * f17;
        float f19 = this.f8223a;
        return f18 >= f17 - f19 && f16 * f17 <= f17 + f19;
    }
}
