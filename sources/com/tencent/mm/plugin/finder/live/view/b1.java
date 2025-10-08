package com.tencent.mm.plugin.finder.live.view;

import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.o22;
import wq4.p22;

/* loaded from: classes9.dex */
public final class b1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveAfterPluginRecommendLiveView f109794d;

    /* renamed from: e */
    public final /* synthetic */ p22 f109795e;

    /* renamed from: f */
    public final /* synthetic */ float f109796f;

    public b1(FinderLiveAfterPluginRecommendLiveView finderLiveAfterPluginRecommendLiveView, p22 p22Var, float f16) {
        this.f109794d = finderLiveAfterPluginRecommendLiveView;
        this.f109795e = p22Var;
        this.f109796f = f16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SimpleLivingCardView simpleLivingCardView = this.f109794d.f109386h;
        o22 o22Var = (o22) this.f109795e.f407000h.get(3);
        simpleLivingCardView.c(o22Var != null ? (FinderObject) o22Var.getCustom(2) : null, 3, this.f109796f);
    }
}
