package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* loaded from: classes6.dex */
public final class l1 extends ViewOutlineProvider {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m1 f177214a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f177215b;

    public l1(m1 m1Var, float f16) {
        this.f177214a = m1Var;
        this.f177215b = f16;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(outline, "outline");
        n1 n1Var = this.f177214a.f177235s;
        if ((n1Var.f177271r == 1) && n1Var.f177262i == 1) {
            outline.setRoundRect(0, 0, (int) (view.getWidth() + this.f177215b), view.getHeight(), this.f177215b);
            return;
        }
        int width = view.getWidth();
        float height = view.getHeight();
        float f16 = this.f177215b;
        outline.setRoundRect(0, 0, width, (int) (height + f16), f16);
    }
}
