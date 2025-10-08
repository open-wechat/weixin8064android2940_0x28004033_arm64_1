package com.tencent.mm.plugin.lite.ui;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes3.dex */
public final class g2 extends ViewOutlineProvider {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f135755a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f135756b;

    public g2(int i16, int i17) {
        this.f135755a = i16;
        this.f135756b = i17;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(outline, "outline");
        if (this.f135755a == this.f135756b) {
            outline.setRect(0, 0, view.getWidth(), view.getHeight());
        } else {
            float fB = is4.a.b(a3.f181960a, 8);
            outline.setRoundRect(0, 0, view.getWidth(), (int) (view.getHeight() + fB), fB);
        }
    }
}
