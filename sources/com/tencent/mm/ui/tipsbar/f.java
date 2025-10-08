package com.tencent.mm.ui.tipsbar;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* loaded from: classes3.dex */
public final class f extends ViewOutlineProvider {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f196717a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f196718b;

    public f(int i16, float f16) {
        this.f196717a = i16;
        this.f196718b = f16;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(outline, "outline");
        int height = view.getHeight();
        outline.setRoundRect(0, 0, view.getWidth(), (int) (this.f196717a + ((height - r1) * this.f196718b)), 0.0f);
    }
}
