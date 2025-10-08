package u0;

/* loaded from: classes12.dex */
public final class d1 {

    /* renamed from: a, reason: collision with root package name */
    public final float f368579a;

    /* renamed from: b, reason: collision with root package name */
    public final float f368580b;

    public d1(float f16, i3.f density) {
        kotlin.jvm.internal.o.g(density, "density");
        this.f368579a = f16;
        float density2 = density.getDensity();
        float f17 = e1.f368583a;
        this.f368580b = density2 * 386.0878f * 160.0f * 0.84f;
    }

    public final c1 a(float f16) {
        double dB = b(f16);
        float f17 = e1.f368583a;
        double d16 = f17 - 1.0d;
        return new c1(f16, (float) (this.f368579a * this.f368580b * Math.exp((f17 / d16) * dB)), (long) (Math.exp(dB / d16) * 1000.0d));
    }

    public final double b(float f16) {
        b bVar = b.f368559a;
        return Math.log((Math.abs(f16) * 0.35f) / (this.f368579a * this.f368580b));
    }
}
