package g9;

import t8.p0;

/* loaded from: classes15.dex */
public final class a implements l {

    /* renamed from: a, reason: collision with root package name */
    public final h9.e f236802a;

    public a(h9.e eVar) {
        this.f236802a = eVar;
    }

    @Override // g9.l
    public m a(p0 p0Var, int[] iArr) {
        long j16 = 25000;
        return new b(p0Var, iArr, this.f236802a, 800000, 10000, j16, j16, 0.75f);
    }
}
