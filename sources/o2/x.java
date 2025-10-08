package o2;

import java.util.Map;

/* loaded from: classes12.dex */
public final class x implements w0, i3.f {

    /* renamed from: d, reason: collision with root package name */
    public final i3.s f316061d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i3.f f316062e;

    public x(i3.f density, i3.s layoutDirection) {
        kotlin.jvm.internal.o.g(density, "density");
        kotlin.jvm.internal.o.g(layoutDirection, "layoutDirection");
        this.f316061d = layoutDirection;
        this.f316062e = density;
    }

    @Override // i3.f
    public long A(long j16) {
        return this.f316062e.A(j16);
    }

    @Override // i3.f
    public long D(float f16) {
        return this.f316062e.D(f16);
    }

    @Override // i3.f
    public int J(float f16) {
        return this.f316062e.J(f16);
    }

    @Override // i3.f
    public float M(long j16) {
        return this.f316062e.M(j16);
    }

    @Override // i3.f
    public float Q(float f16) {
        return this.f316062e.Q(f16);
    }

    @Override // o2.w0
    public t0 R(int i16, int i17, Map map, di5.l lVar) {
        return u0.a(this, i16, i17, map, lVar);
    }

    @Override // i3.f
    public long d(long j16) {
        return this.f316062e.d(j16);
    }

    @Override // i3.f
    public float getDensity() {
        return this.f316062e.getDensity();
    }

    @Override // i3.f
    public float getFontScale() {
        return this.f316062e.getFontScale();
    }

    @Override // o2.u
    public i3.s getLayoutDirection() {
        return this.f316061d;
    }

    @Override // i3.f
    public float r(int i16) {
        return this.f316062e.r(i16);
    }

    @Override // i3.f
    public float s(float f16) {
        return this.f316062e.s(f16);
    }
}
