package q2;

import java.util.Map;

/* loaded from: classes12.dex */
public final class j0 implements o2.w0, i3.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f332406d;

    public j0(w wVar) {
        this.f332406d = wVar;
    }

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

    @Override // o2.w0
    public o2.t0 R(int i16, int i17, Map map, di5.l lVar) {
        return o2.u0.a(this, i16, i17, map, lVar);
    }

    @Override // i3.f
    public long d(long j16) {
        return i3.e.c(this, j16);
    }

    @Override // i3.f
    public float getDensity() {
        return this.f332406d.f332497v.getDensity();
    }

    @Override // i3.f
    public float getFontScale() {
        return this.f332406d.f332497v.getFontScale();
    }

    @Override // o2.u
    public i3.s getLayoutDirection() {
        return this.f332406d.f332499x;
    }

    @Override // i3.f
    public float r(int i16) {
        return i3.e.b(this, i16);
    }

    @Override // i3.f
    public float s(float f16) {
        return f16 / getDensity();
    }
}
