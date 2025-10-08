package com.tencent.mm.plugin.finder.live.view;

import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.o22;
import wq4.p22;

/* loaded from: classes9.dex */
public final class z0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveAfterPluginRecommendLiveView f110433d;

    /* renamed from: e */
    public final /* synthetic */ p22 f110434e;

    /* renamed from: f */
    public final /* synthetic */ float f110435f;

    public z0(FinderLiveAfterPluginRecommendLiveView finderLiveAfterPluginRecommendLiveView, p22 p22Var, float f16) {
        this.f110433d = finderLiveAfterPluginRecommendLiveView;
        this.f110434e = p22Var;
        this.f110435f = f16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SimpleLivingCardView simpleLivingCardView = this.f110433d.f109384f;
        o22 o22Var = (o22) this.f110434e.f407000h.get(1);
        simpleLivingCardView.c(o22Var != null ? (FinderObject) o22Var.getCustom(2) : null, 1, this.f110435f);
    }
}
