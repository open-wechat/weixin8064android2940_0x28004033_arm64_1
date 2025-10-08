package dj;

import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final i0 f211841d = new i0();

    public i0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        PInt pInt = new PInt();
        PInt pInt2 = new PInt();
        iw1.e0 e0Var = (iw1.e0) bv4.n0.c(iw1.e0.class);
        iw1.c0 c0Var = iw1.c0.clicfg_miniprogram_open_admb_in_motivating_v3;
        boolean zSa = ((oy1.e) e0Var).Sa(c0Var, pInt, pInt2);
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(c0Var, -1);
        m2.j("MagicAdvertiseFeatureService", "motivateAdOpen value: " + iSa + ", groupId: " + pInt2.value + ", hit: " + zSa + ' ', null);
        return new ej.k(iSa == 1, zSa ? pInt2.value : 0);
    }
}
