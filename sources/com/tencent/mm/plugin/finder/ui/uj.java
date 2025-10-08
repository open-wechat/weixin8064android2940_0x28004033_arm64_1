package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.ui.widget.SwipeBackLayout;

/* loaded from: classes9.dex */
public final class uj implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SwipeBackLayout f122167d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMFinderUI f122168e;

    public uj(SwipeBackLayout swipeBackLayout, MMFinderUI mMFinderUI) {
        this.f122167d = swipeBackLayout;
        this.f122168e = mMFinderUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SwipeBackLayout swipeBackLayout = this.f122167d;
        swipeBackLayout.setNeedRequestActivityTranslucent(true);
        swipeBackLayout.d(false);
        MMFinderUI mMFinderUI = this.f122168e;
        if (mMFinderUI.M6()) {
            tw4.f.b(mMFinderUI);
        }
    }
}
