package com.tencent.mm.plugin.lite.ui;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes3.dex */
public final class c2 extends ViewOutlineProvider {
    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(outline, "outline");
        float fB = is4.a.b(a3.f181960a, 8);
        outline.setRoundRect(0, 0, view.getWidth(), (int) (view.getHeight() + fB), fB);
    }
}
