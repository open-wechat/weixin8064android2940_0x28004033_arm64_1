package com.tencent.mm.plugin.finder.live.view;

import android.view.View;

/* loaded from: classes.dex */
public final class q7 extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ FinderLiveLocationView f110234a;

    public q7(FinderLiveLocationView finderLiveLocationView) {
        this.f110234a = finderLiveLocationView;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            FinderLiveLocationView.e(this.f110234a, 1);
        }
    }
}
