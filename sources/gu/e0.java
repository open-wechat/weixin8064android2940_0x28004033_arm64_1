package gu;

import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final e0 f255896d = new e0();

    public e0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        int iN = ((r4) ((oh5.n) f0.f255907f).getValue()).n("RecycleFlutterEnginOnBackground", -1);
        if (iN == 0) {
            return Boolean.FALSE;
        }
        if (iN == 1) {
            return Boolean.TRUE;
        }
        Boolean boolValueOf = Boolean.valueOf(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_biz_rccycle_flutter_engin_on_background, 1) == 1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BrandServiceFlutterInstantsHelper", "recycleFlutterEnginOnBackground " + boolValueOf.booleanValue(), null);
        return boolValueOf;
    }
}
