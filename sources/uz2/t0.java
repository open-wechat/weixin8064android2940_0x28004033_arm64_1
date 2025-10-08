package uz2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class t0 implements i15.a {

    /* renamed from: a, reason: collision with root package name */
    public final w65.d f377100a;

    public t0(w65.d dVar) {
        this.f377100a = dVar;
    }

    @Override // i15.a
    public void a() {
        w65.d dVar = this.f377100a;
        if (dVar != null) {
            dVar.c(true, false, 0);
        }
    }

    @Override // i15.a
    public void b(int i16, int i17) {
        if (i16 > i17) {
            return;
        }
        float f16 = 1 - ((i16 * 1.0f) / i17);
        w65.d dVar = this.f377100a;
        if (dVar != null) {
            dVar.a(f16);
        }
        m2.j("FinderWeComHalfDrawListener", "onHeightChanged " + i16 + " percent\uff1a" + f16, null);
    }

    @Override // i15.a
    public void c() {
        w65.d dVar = this.f377100a;
        if (dVar != null) {
            dVar.c(false, true, 0);
        }
    }

    @Override // i15.a
    public void d() {
        w65.d dVar = this.f377100a;
        if (dVar != null) {
            dVar.c(false, false, 0);
        }
    }

    @Override // i15.a
    public void e() {
        w65.d dVar = this.f377100a;
        if (dVar != null) {
            dVar.c(true, true, 0);
        }
    }
}
