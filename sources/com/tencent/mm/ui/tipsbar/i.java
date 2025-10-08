package com.tencent.mm.ui.tipsbar;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* loaded from: classes3.dex */
public final class i extends ViewOutlineProvider {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f196723a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f196724b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f196725c;

    public i(int i16, int i17, float f16) {
        this.f196723a = i16;
        this.f196724b = i17;
        this.f196725c = f16;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(outline, "outline");
        outline.setRoundRect(0, 0, view.getWidth(), (int) (this.f196723a + ((this.f196724b - r0) * this.f196725c)), 0.0f);
    }
}
