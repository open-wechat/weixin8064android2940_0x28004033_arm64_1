package com.tencent.mm.plugin.finder.live.view;

import android.view.View;

/* loaded from: classes9.dex */
public final class b3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveCameraOptBeautyPowerfulDetailsViewV2 f109797d;

    public b3(FinderLiveCameraOptBeautyPowerfulDetailsViewV2 finderLiveCameraOptBeautyPowerfulDetailsViewV2) {
        this.f109797d = finderLiveCameraOptBeautyPowerfulDetailsViewV2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        FinderLiveCameraOptBeautyPowerfulDetailsViewV2 finderLiveCameraOptBeautyPowerfulDetailsViewV2 = this.f109797d;
        androidx.recyclerview.widget.h3 h3VarO0 = finderLiveCameraOptBeautyPowerfulDetailsViewV2.f109436w.o0(ph5.n0.a0(finderLiveCameraOptBeautyPowerfulDetailsViewV2.getEffectItems(), finderLiveCameraOptBeautyPowerfulDetailsViewV2.getSelectedEffect()));
        finderLiveCameraOptBeautyPowerfulDetailsViewV2.f109436w.smoothScrollBy(((h3VarO0 == null || (view = h3VarO0.itemView) == null) ? 0 : ah0.v.s(view)[0]) - finderLiveCameraOptBeautyPowerfulDetailsViewV2.C, 0);
    }
}
