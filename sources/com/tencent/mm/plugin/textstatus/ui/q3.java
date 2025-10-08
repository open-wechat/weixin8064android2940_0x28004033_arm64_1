package com.tencent.mm.plugin.textstatus.ui;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* loaded from: classes3.dex */
public final class q3 extends ViewOutlineProvider {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f164255a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f164256b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f164257c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f164258d;

    public q3(int i16, int i17, float f16, int i18) {
        this.f164255a = i16;
        this.f164256b = i17;
        this.f164257c = f16;
        this.f164258d = i18;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(outline, "outline");
        int width = view.getWidth();
        float f16 = this.f164257c;
        if (width != 0 && view.getHeight() != 0) {
            float width2 = this.f164255a / view.getWidth();
            float height = this.f164256b / view.getHeight();
            view.setScaleX(width2 + ((1.0f - width2) * f16));
            view.setScaleY(height + ((1.0f - height) * f16));
        }
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), (((double) f16) >= 0.9d ? Float.valueOf(0.0f) : Integer.valueOf(this.f164258d)).floatValue());
    }
}
