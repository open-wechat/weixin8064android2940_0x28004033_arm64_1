package cv;

import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final k1 f206251d = new k1();

    public k1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        int iN = ((r4) ((oh5.n) l1.f206261f).getValue()).n("RecycleFlutterEnginOnBackground", -1);
        if (iN == 0) {
            return Boolean.FALSE;
        }
        if (iN == 1) {
            return Boolean.TRUE;
        }
        Boolean boolValueOf = Boolean.valueOf(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_biz_rccycle_flutter_engin_on_background, 1) == 1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizFlutterInstantsHelper", "recycleFlutterEnginOnBackground " + boolValueOf.booleanValue(), null);
        return boolValueOf;
    }
}
