package com.tencent.mm.plugin.finder.live.view;

import android.view.View;

/* loaded from: classes9.dex */
public final class h3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveCameraOptBeautyPowerfulDetailsViewV2 f109987d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f109988e;

    public h3(FinderLiveCameraOptBeautyPowerfulDetailsViewV2 finderLiveCameraOptBeautyPowerfulDetailsViewV2, kotlin.jvm.internal.f0 f0Var) {
        this.f109987d = finderLiveCameraOptBeautyPowerfulDetailsViewV2;
        this.f109988e = f0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        FinderLiveCameraOptBeautyPowerfulDetailsViewV2 finderLiveCameraOptBeautyPowerfulDetailsViewV2 = this.f109987d;
        androidx.recyclerview.widget.h3 h3VarO0 = finderLiveCameraOptBeautyPowerfulDetailsViewV2.f109436w.o0(this.f109988e.f292775d);
        finderLiveCameraOptBeautyPowerfulDetailsViewV2.f109436w.scrollBy((h3VarO0 == null || (view = h3VarO0.itemView) == null) ? 0 : ah0.v.s(view)[0], 0);
    }
}
