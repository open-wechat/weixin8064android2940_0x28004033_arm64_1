package com.tencent.mm.plugin.finder.live.widget;

import android.view.ViewGroup;
import android.widget.FrameLayout;

/* loaded from: classes3.dex */
public final class vq implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ cr f113462d;

    public vq(cr crVar) {
        this.f113462d = crVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        cr crVar = this.f113462d;
        com.tencent.mm.ui.widget.dialog.v1 v1Var = crVar.B;
        if (v1Var == null || (viewGroup = v1Var.C) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        com.tencent.mm.ui.widget.dialog.v1 v1Var2 = crVar.B;
        layoutParams2.height = (v1Var2 == null || (viewGroup2 = v1Var2.B) == null) ? 0 : viewGroup2.getHeight();
        viewGroup.setLayoutParams(layoutParams2);
    }
}
