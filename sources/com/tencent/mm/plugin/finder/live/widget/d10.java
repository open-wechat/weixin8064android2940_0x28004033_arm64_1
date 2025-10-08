package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes.dex */
public final class d10 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public static final d10 f111523a = new d10();

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        if (i16 == 0 && fVar.f66521b == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", "ljd do CgiFinderLiveRespondGameInvitation success", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderLiveVisitorGameTeamWidget", "ljd do CgiFinderLiveRespondGameInvitation fail errType:%d, errCode:%d, errMsg:%s", Integer.valueOf(i16), Integer.valueOf(fVar.f66521b), fVar.f66522c);
        }
        return oh5.f0.f319900a;
    }
}
