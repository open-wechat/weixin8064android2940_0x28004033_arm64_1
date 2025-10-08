package com.tencent.mm.plugin.finder.live.view;

import android.view.View;

/* loaded from: classes3.dex */
public final class h4 extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ FinderLiveCameraOptBeautyPowerfulSuitViewV2 f109989a;

    public h4(FinderLiveCameraOptBeautyPowerfulSuitViewV2 finderLiveCameraOptBeautyPowerfulSuitViewV2) {
        this.f109989a = finderLiveCameraOptBeautyPowerfulSuitViewV2;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        com.tencent.mm.plugin.finder.live.plugin.i outSidePlugin;
        y62.k0 k0Var;
        kotlin.jvm.internal.o.g(view, "view");
        if (!z16 || (outSidePlugin = this.f109989a.getOutSidePlugin()) == null || (k0Var = (y62.k0) outSidePlugin.T0(y62.k0.class)) == null) {
            return;
        }
        k0Var.O3(3, 1);
    }
}
