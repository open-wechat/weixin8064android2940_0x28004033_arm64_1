package com.tencent.mm.plugin.appbrand.utils;

import android.view.accessibility.AccessibilityManager;

/* loaded from: classes8.dex */
public final class i implements l2 {

    /* renamed from: d, reason: collision with root package name */
    public static final i f85221d = new i();

    /* renamed from: e, reason: collision with root package name */
    public static final oh5.g f85222e = oh5.h.a(e.f85174d);

    /* renamed from: f, reason: collision with root package name */
    public static final oh5.g f85223f = oh5.h.a(h.f85209d);

    @Override // com.tencent.mm.plugin.appbrand.utils.l2
    public boolean isEnable() {
        AccessibilityManager accessibilityManager = (AccessibilityManager) ((oh5.n) f85222e).getValue();
        if (accessibilityManager != null) {
            return accessibilityManager.isTouchExplorationEnabled();
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.l2
    public at4.g r8() {
        return (at4.g) ((oh5.n) f85223f).getValue();
    }
}
