package pa0;

import com.tencent.mm.repairer.config.ting.RepairerConfigTingCenterRecommendRequestLimit;

/* loaded from: classes.dex */
public final class d4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final d4 f325945d = new d4();

    public d4() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        int iTa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigTingCenterRecommendRequestLimit());
        long j16 = (iTa >= 60 ? (iTa + 2) * 60 : iTa * 60) * 1000;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingTaskBarRecommendService", "tingConfig syncTaskBarRecommendDurationLimitMs: " + j16 + ", configLimitMin: " + iTa, null);
        return Long.valueOf(j16);
    }
}
