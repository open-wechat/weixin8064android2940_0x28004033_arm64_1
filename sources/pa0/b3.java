package pa0;

import com.tencent.mm.repairer.config.ting.RepairerConfigTingEnableFloatBallAutoCollapse;

/* loaded from: classes.dex */
public final class b3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final b3 f325923d = new b3();

    public b3() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        int iTa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigTingEnableFloatBallAutoCollapse());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingFloatBallConfigService", "tingConfig enableTingFloatBallAutoCollapse: " + iTa, null);
        return Boolean.valueOf(iTa == 1);
    }
}
