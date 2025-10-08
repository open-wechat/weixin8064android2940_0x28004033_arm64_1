package com.tencent.mm.plugin.appbrand.ui;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* loaded from: classes6.dex */
public final class s5 extends View.AccessibilityDelegate {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f84974a;

    public s5(View view) {
        this.f84974a = view;
    }

    @Override // android.view.View.AccessibilityDelegate
    public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
        kotlin.jvm.internal.o.g(host, "host");
        kotlin.jvm.internal.o.g(info, "info");
        super.onInitializeAccessibilityNodeInfo(host, info);
        if (info.isSelected()) {
            return;
        }
        info.setTraversalAfter(this.f84974a);
        info.setTraversalBefore(null);
    }
}
