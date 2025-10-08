package com.tencent.mm.plugin.webview.luggage;

import android.view.accessibility.AccessibilityManager;

/* loaded from: classes6.dex */
public class h1 implements AccessibilityManager.AccessibilityStateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f172184a;

    public h1(e0 e0Var) {
        this.f172184a = e0Var;
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public void onAccessibilityStateChanged(boolean z16) {
        this.f172184a.f443451i.c(new g1(this, z16));
    }
}
