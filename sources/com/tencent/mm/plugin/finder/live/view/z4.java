package com.tencent.mm.plugin.finder.live.view;

import android.view.View;

/* loaded from: classes13.dex */
public final class z4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveCameraOptMakeupSubDetailsView f110441d;

    public z4(FinderLiveCameraOptMakeupSubDetailsView finderLiveCameraOptMakeupSubDetailsView) {
        this.f110441d = finderLiveCameraOptMakeupSubDetailsView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        FinderLiveCameraOptMakeupSubDetailsView finderLiveCameraOptMakeupSubDetailsView = this.f110441d;
        androidx.recyclerview.widget.h3 h3VarO0 = finderLiveCameraOptMakeupSubDetailsView.f109468t.o0(ph5.n0.a0(finderLiveCameraOptMakeupSubDetailsView.getSubMakeupItems(), finderLiveCameraOptMakeupSubDetailsView.getSelectedEffect()));
        finderLiveCameraOptMakeupSubDetailsView.f109468t.smoothScrollBy(((h3VarO0 == null || (view = h3VarO0.itemView) == null) ? 0 : ah0.v.s(view)[0]) - finderLiveCameraOptMakeupSubDetailsView.f109473y, 0);
    }
}
