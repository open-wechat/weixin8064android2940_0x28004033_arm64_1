package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.ui.widget.SwipeBackLayout;

/* loaded from: classes9.dex */
public final class vj implements y45.t2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MMFinderUI f122200a;

    public vj(MMFinderUI mMFinderUI) {
        this.f122200a = mMFinderUI;
    }

    @Override // y45.t2
    public void a(int i16) {
        this.f122200a.R6(i16);
    }

    @Override // y45.t2
    public void b(int i16, int i17, int i18, int i19, float f16) {
        this.f122200a.Q6(i16, i17, i18, i19, f16);
    }

    @Override // y45.t2
    public void c() {
        MMFinderUI mMFinderUI = this.f122200a;
        SwipeBackLayout swipeBackLayout = mMFinderUI.getSwipeBackLayout();
        if (swipeBackLayout != null) {
            swipeBackLayout.post(new uj(swipeBackLayout, mMFinderUI));
        }
    }
}
