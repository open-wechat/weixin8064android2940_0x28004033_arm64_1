package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.plugin.finder.live.view.FinderLiveCameraOptMakeupView;

/* loaded from: classes3.dex */
public final class ea implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ fa f111667d;

    public ea(fa faVar) {
        this.f111667d = faVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        FinderLiveCameraOptMakeupView finderLiveCameraOptMakeupView = this.f111667d.f111788d;
        if (finderLiveCameraOptMakeupView != null) {
            finderLiveCameraOptMakeupView.b();
        }
    }
}
