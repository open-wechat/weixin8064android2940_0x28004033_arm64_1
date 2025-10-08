package com.tencent.mm.plugin.finder.live.view;

import android.view.View;

/* loaded from: classes3.dex */
public final class n5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveCameraOptMakeupView f110149d;

    public n5(FinderLiveCameraOptMakeupView finderLiveCameraOptMakeupView) {
        this.f110149d = finderLiveCameraOptMakeupView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        FinderLiveCameraOptMakeupView finderLiveCameraOptMakeupView = this.f110149d;
        androidx.recyclerview.widget.h3 h3VarO0 = finderLiveCameraOptMakeupView.getRv().o0(ph5.n0.a0(finderLiveCameraOptMakeupView.getEffectItems(), finderLiveCameraOptMakeupView.selectedMakeup));
        finderLiveCameraOptMakeupView.getRv().smoothScrollBy(((h3VarO0 == null || (view = h3VarO0.itemView) == null) ? 0 : ah0.v.s(view)[0]) - finderLiveCameraOptMakeupView.f109482o, 0);
    }
}
