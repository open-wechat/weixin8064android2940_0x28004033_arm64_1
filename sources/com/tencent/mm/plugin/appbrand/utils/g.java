package com.tencent.mm.plugin.appbrand.utils;

import android.view.accessibility.AccessibilityManager;

/* loaded from: classes8.dex */
public final class g implements AccessibilityManager.TouchExplorationStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f85200d;

    public g(f fVar) {
        this.f85200d = fVar;
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z16) {
        this.f85200d.notify(Boolean.valueOf(z16));
    }
}
