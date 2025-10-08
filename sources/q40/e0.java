package q40;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.mm_foundation.MMLocationGeoMode;

/* loaded from: classes10.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ g0 f332949d;

    /* renamed from: e */
    public final /* synthetic */ MMLocationGeoMode f332950e;

    /* renamed from: f */
    public final /* synthetic */ d1 f332951f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(g0 g0Var, long j16, MMLocationGeoMode mMLocationGeoMode, d1 d1Var) {
        super(1);
        this.f332949d = g0Var;
        this.f332950e = mMLocationGeoMode;
        this.f332951f = d1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        d1 d1Var = this.f332951f;
        g0 g0Var = this.f332949d;
        if (zBooleanValue) {
            g0Var.getClass();
            f0 f0Var = new f0(g0Var, d1Var);
            StringBuilder sb6 = new StringBuilder("getUserCurrentLocationWithPermissionGranted: start ");
            MMLocationGeoMode mMLocationGeoMode = this.f332950e;
            sb6.append(mMLocationGeoMode);
            m2.j(g0Var.f332959d, sb6.toString(), null);
            if (mMLocationGeoMode == MMLocationGeoMode.GCJ02) {
                ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
                ru0.p.d().h(f0Var, false);
            } else {
                ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
                ru0.p.d().i(f0Var, false);
            }
        } else {
            m2.j(g0Var.f332959d, "getUserCurrentLocationWithPermissionNotGranted: ", null);
            d1Var.a(null);
        }
        return oh5.f0.f319900a;
    }
}
