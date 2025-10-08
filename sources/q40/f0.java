package q40;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.mm_foundation.MMUserLocationInfo;

/* loaded from: classes10.dex */
public final class f0 implements ru0.c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f332954d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d1 f332955e;

    public f0(g0 g0Var, d1 d1Var) {
        this.f332954d = g0Var;
        this.f332955e = d1Var;
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
        ru0.p.d().k(this);
        m2.j(this.f332954d.f332959d, "getUserCurrentLocation: isOk=" + z16 + ", [" + f17 + ',' + f16 + "], accuracy=" + d17, null);
        d1 d1Var = this.f332955e;
        if (z16) {
            d1Var.a(new MMUserLocationInfo(f16, f17, d17, d17));
            return true;
        }
        d1Var.a(null);
        return true;
    }
}
