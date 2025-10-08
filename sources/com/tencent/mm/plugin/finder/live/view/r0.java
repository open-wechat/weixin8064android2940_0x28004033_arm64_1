package com.tencent.mm.plugin.finder.live.view;

import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes9.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveAfterPluginRecommendLiveView f110251d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(FinderLiveAfterPluginRecommendLiveView finderLiveAfterPluginRecommendLiveView) {
        super(1);
        this.f110251d = finderLiveAfterPluginRecommendLiveView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderObject it = (FinderObject) obj;
        kotlin.jvm.internal.o.g(it, "it");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveAfterPluginRecommendLiveView", "player onListCallback start", null);
        int i16 = FinderLiveAfterPluginRecommendLiveView.f109381w;
        FinderLiveAfterPluginRecommendLiveView finderLiveAfterPluginRecommendLiveView = this.f110251d;
        finderLiveAfterPluginRecommendLiveView.getClass();
        finderLiveAfterPluginRecommendLiveView.c(it, yc2.u1.f434599v, null);
        return oh5.f0.f319900a;
    }
}
