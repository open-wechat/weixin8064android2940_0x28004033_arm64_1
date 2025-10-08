package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes.dex */
public final class ab extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderLivePersonalCenterUI f103932d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ab(FinderLivePersonalCenterUI finderLivePersonalCenterUI) {
        super(1);
        this.f103932d = finderLivePersonalCenterUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.plugin.finder.extension.reddot.a it = (com.tencent.mm.plugin.finder.extension.reddot.a) obj;
        kotlin.jvm.internal.o.g(it, "it");
        FinderLivePersonalCenterUI finderLivePersonalCenterUI = this.f103932d;
        boolean z16 = it.f99557a;
        finderLivePersonalCenterUI.updateOptionMenuRedDot(0, z16);
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j(finderLivePersonalCenterUI.f103599s, "createLiveReddot Live_PersonalCenter_StartLive expose, time:" + nt0.kc.c(), null);
            com.tencent.mm.plugin.finder.extension.reddot.ra raVar = it.f99559c;
            if (raVar != null) {
                pp2.z8.Q0(((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke(), raVar, "live.personalcenter.startlive", nt0.kc.c(), false, 8, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
