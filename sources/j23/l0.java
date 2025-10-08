package j23;

import ph5.c1;

/* loaded from: classes6.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final l0 f276237d = new l0();

    public l0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        oh5.g gVar = m0.f276238a;
        oh5.l lVar = new oh5.l("MagicWxGameDynamicCard", Boolean.valueOf(qy1.d.g().l("clicfg_magic_wxgamedynamic_use_udr", false, true, true)));
        oh5.l lVar2 = new oh5.l("MagicNativeFinderCard", Boolean.valueOf(qy1.d.g().l("clicfg_magicfindercardnative_use_udr", false, true, true)));
        oh5.l lVar3 = new oh5.l("MagicAdMiniProgram", Boolean.valueOf(qy1.d.g().l("clicfg_magic_adminiprogram_use_udr", false, true, true)));
        oh5.l lVar4 = new oh5.l("MagicGameLoading", Boolean.valueOf(qy1.d.g().l("clicfg_magic_gameloading_use_udr", false, true, true)));
        oh5.l lVar5 = new oh5.l("MagicLiveCard", Boolean.valueOf(qy1.d.g().l("clicfg_magic_livecard_use_udr", false, true, true)));
        Boolean bool = Boolean.TRUE;
        return c1.h(lVar, lVar2, lVar3, lVar4, lVar5, new oh5.l("MagicBrandService", bool), new oh5.l("MagicAdBrandService", bool), new oh5.l("MagicEcsTimeline", bool), new oh5.l("MagicEcsTimelineSubscribe", bool), new oh5.l("MagicAdPlayableBasic", Boolean.valueOf(qy1.d.g().l("clicfg_magic_adplayablebasic_use_udr", false, true, true))), new oh5.l("MagicSclPublicService", Boolean.valueOf(qy1.d.g().l("clicfg_magic_scl_use_udr", false, true, true))), new oh5.l("MagicAdPublicService", bool), new oh5.l("MagicEcsPublicService", bool), new oh5.l("MagicFinderCard", Boolean.valueOf(qy1.d.g().l("clicfg_magicfindercard_use_udr", false, true, true))), new oh5.l("MagicEcsKFDynamicCard", bool));
    }
}
