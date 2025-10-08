package com.tencent.mm.plugin.appbrand.utils;

import android.view.accessibility.AccessibilityManager;

/* loaded from: classes8.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final h f85209d = new h();

    public h() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        f fVar = new f();
        i iVar = i.f85221d;
        AccessibilityManager accessibilityManager = (AccessibilityManager) ((oh5.n) i.f85222e).getValue();
        if (accessibilityManager != null) {
            accessibilityManager.addTouchExplorationStateChangeListener(new g(fVar));
        }
        return fVar;
    }
}
