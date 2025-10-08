package com.tencent.mm.plugin.finder.live.view;

import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.o22;
import wq4.p22;

/* loaded from: classes9.dex */
public final class y0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveAfterPluginRecommendLiveView f110397d;

    /* renamed from: e */
    public final /* synthetic */ p22 f110398e;

    /* renamed from: f */
    public final /* synthetic */ float f110399f;

    public y0(FinderLiveAfterPluginRecommendLiveView finderLiveAfterPluginRecommendLiveView, p22 p22Var, float f16) {
        this.f110397d = finderLiveAfterPluginRecommendLiveView;
        this.f110398e = p22Var;
        this.f110399f = f16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SimpleLivingCardView simpleLivingCardView = this.f110397d.f109383e;
        o22 o22Var = (o22) this.f110398e.f407000h.get(0);
        simpleLivingCardView.c(o22Var != null ? (FinderObject) o22Var.getCustom(2) : null, 0, this.f110399f);
    }
}
