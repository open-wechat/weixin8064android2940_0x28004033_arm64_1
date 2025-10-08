package com.tencent.mm.plugin.finder.live.view;

import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.o22;
import wq4.p22;

/* loaded from: classes9.dex */
public final class a1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveAfterPluginRecommendLiveView f109771d;

    /* renamed from: e */
    public final /* synthetic */ p22 f109772e;

    /* renamed from: f */
    public final /* synthetic */ float f109773f;

    public a1(FinderLiveAfterPluginRecommendLiveView finderLiveAfterPluginRecommendLiveView, p22 p22Var, float f16) {
        this.f109771d = finderLiveAfterPluginRecommendLiveView;
        this.f109772e = p22Var;
        this.f109773f = f16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SimpleLivingCardView simpleLivingCardView = this.f109771d.f109385g;
        o22 o22Var = (o22) this.f109772e.f407000h.get(2);
        simpleLivingCardView.c(o22Var != null ? (FinderObject) o22Var.getCustom(2) : null, 2, this.f109773f);
    }
}
