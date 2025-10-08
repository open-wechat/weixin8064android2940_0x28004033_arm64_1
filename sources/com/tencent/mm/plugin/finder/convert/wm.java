package com.tencent.mm.plugin.finder.convert;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* loaded from: classes3.dex */
public final class wm extends ViewOutlineProvider {
    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(outline, "outline");
        int iA = s65.x.a(view.getContext(), 2.0f);
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight() + iA, iA);
    }
}
