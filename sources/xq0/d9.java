package xq0;

import com.tencent.mm.repairer.config.mjpublisher.shoot_composing.RepairerConfigShootComposingShootGuideDelay;

/* loaded from: classes6.dex */
public final class d9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final d9 f426305d = new d9();

    public d9() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        ((js0.m0) ((zj0.h0) bv4.n0.c(zj0.h0.class))).getClass();
        int iG = v55.c1.f378898a.g(new RepairerConfigShootComposingShootGuideDelay());
        return Long.valueOf(iG != 1 ? iG != 2 ? r0.ga(iw1.c0.clicfg_finder_maas_mj_publisher_shoot_guide_delay, 8) * 1000 : 8000L : 3000L);
    }
}
