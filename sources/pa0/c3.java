package pa0;

import com.tencent.mm.repairer.config.ting.RepairerConfigTingFloatBallAutoCollapseDelayTime;

/* loaded from: classes.dex */
public final class c3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final c3 f325933d = new c3();

    public c3() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Integer numValueOf = Integer.valueOf(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigTingFloatBallAutoCollapseDelayTime()));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingFloatBallConfigService", "tingConfig tingFloatBallAutoCollapseDelaySecond: " + numValueOf.intValue(), null);
        return numValueOf;
    }
}
