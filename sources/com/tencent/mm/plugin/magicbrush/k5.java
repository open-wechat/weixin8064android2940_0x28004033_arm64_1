package com.tencent.mm.plugin.magicbrush;

import java.util.List;
import java.util.Map;

@cv4.b
/* loaded from: classes8.dex */
public final class k5 extends bv4.w implements w3 {

    /* renamed from: d */
    public final Map f139313d;

    public k5() {
        oh5.l lVar = new oh5.l("MagicLiveCard", ph5.c0.i(new d33.k(), new r33.a("MagicLiveCard"), new r33.d("MagicLiveCard"), new i33.k(), new i33.j(), new j33.c(), new j33.b(), new d33.h(), new d33.f()));
        b33.c cVar = b33.c.f11680a;
        oh5.l lVar2 = new oh5.l("MagicBrandService", cVar.a("MagicBrandService"));
        oh5.l lVar3 = new oh5.l("MagicAdBrandService", cVar.a("MagicAdBrandService"));
        oh5.l lVar4 = new oh5.l("MagicSclDemo", cVar.a("MagicAdBrandService"));
        oh5.l lVar5 = new oh5.l("MagicAdLandPage", ph5.n0.r0(ph5.c0.i(new r33.a("MagicAdLandPage"), new r33.d("MagicAdLandPage"), new i33.k(), new i33.j(), new j33.c(), new j33.b(), new m33.d(), new m33.f()), ph5.c0.i(new d33.s(), new d33.t(), new d33.c(), new d33.h(), new h33.b(), new d33.l(), new d33.k())));
        oh5.l lVar6 = new oh5.l("MagicReward", ph5.c0.i(new m33.f(), new m33.d()));
        c33.a aVar = c33.a.f19370a;
        this.f139313d = ph5.c1.j(lVar, lVar2, lVar3, lVar4, lVar5, lVar6, new oh5.l("MagicFinderCard", aVar.a()), new oh5.l("MagicNativeFinderCard", aVar.a()), new oh5.l("MagicGameLoading", ph5.c0.i(new r33.d("MagicGameLoading"), new r33.a("MagicGameLoading"), new m33.f(), new m33.d())), new oh5.l("MagicAdPublicService", ph5.c0.i(new r33.d("MagicAdPublicService"), new r33.a("MagicAdPublicService"), new m33.f(), new m33.d())), new oh5.l("MagicSclPublicService", ph5.c0.i(new m33.f(), new m33.d())), new oh5.l("MagicSclNativeDemo", ph5.c0.i(new r33.d("MagicSclNativeDemo"), new r33.a("MagicSclNativeDemo"), new m33.f(), new m33.d())), new oh5.l("MagicWxGameDynamicCard", ph5.c0.i(new r33.d("MagicWxGameDynamicCard"), new r33.a("MagicWxGameDynamicCard"), new m33.f(), new m33.d(), new i33.k(), new i33.j(), new j33.c(), new i33.e(), new j33.b(), new d33.h(), new d33.l(), new d33.k(), new d33.s(), new d33.t(), new d33.r(), new q33.b(), new e33.b())), new oh5.l("MagicAdMiniProgram", ph5.c0.i(new m33.f(), new m33.d(), new m33.c(), new i33.k(), new i33.j(), new d33.h(), new d33.l(), new d33.c(), new d33.s(), new r33.a("MagicAdMiniProgram"), new d33.t(), new sk0.d(), new sk0.g(), new sk0.e(), new sk0.a(), new d33.k())), new oh5.l("MagicEcsKFDynamicCard", ph5.c0.i(new r33.d("MagicEcsKFDynamicCard"), new r33.a("MagicEcsKFDynamicCard"), new m33.f(), new m33.d(), new d33.i(), new d33.m(), new d33.e(), new d33.l(), new i33.k(), new j33.c(), new j33.b(), new d33.s(), new d33.t(), new d33.c(), new i33.j(), new d33.h(), new h33.b(), new m33.c(), new i33.e())), new oh5.l("MagicEcsTimeline", cVar.a("MagicEcsTimeline")), new oh5.l("MagicEcsTimelineSubscribe", cVar.a("MagicEcsTimelineSubscribe")));
    }

    public final List aa() {
        return ph5.c0.i(new y23.b(), new y23.e(), new y23.i(), new v23.b(), new y23.a(), new n33.a(), new n33.b(), new k33.a(), new k33.b());
    }

    public final List da() {
        return ph5.c0.i(new x23.b(), new o33.h(), new o33.j(), new o33.d());
    }

    public final List fa() {
        return ph5.c0.i(new w23.b(z23.c.class), new w23.b(z23.e.class), new w23.b(z23.i.class), new w23.b(z23.g.class), new w23.b(z23.m.class), new w23.b(z23.k.class));
    }

    public final List ga() {
        return ph5.c0.i(new g33.d(), new g33.f(), new g33.b(), new g33.e());
    }

    public List ma(String key) {
        kotlin.jvm.internal.o.g(key, "key");
        List list = (List) this.f139313d.get(key);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return list == null ? ph5.p0.f327427d : list;
    }

    public final List sa() {
        return ph5.c0.i(new l33.o(), new l33.g(), new l33.j(), new l33.p(), new l33.l(), new l33.k(), new l33.e(), new l33.f(), new l33.m(), new l33.n(), new l33.h(), new l33.i());
    }
}
