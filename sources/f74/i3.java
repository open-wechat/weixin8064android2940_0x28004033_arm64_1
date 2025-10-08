package f74;

import com.tencent.unit_rc.BaseObject;
import java.util.Map;

/* loaded from: classes9.dex */
public abstract class i3 extends BaseObject implements u01.e0 {

    /* renamed from: d, reason: collision with root package name */
    public static final h3 f226753d = new h3(null);

    @Override // u01.e0
    public void A0(u01.g0 g0Var, di5.l lVar) {
        if (g0Var != null) {
            g0(g0Var, g0Var instanceof j3 ? ((j3) g0Var).f226767e : ph5.c1.r(c94.f.c(g0Var.D0())), lVar);
        } else {
            int i16 = uk.b.f373543a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PlatformHybridRouter", "handleOpen params cannot be null", null);
        }
    }

    public abstract void g0(u01.g0 g0Var, Map map, di5.l lVar);
}
