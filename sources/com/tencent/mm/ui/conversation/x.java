package com.tencent.mm.ui.conversation;

import android.graphics.Rect;
import android.view.View;
import android.view.WindowInsets;

/* loaded from: classes9.dex */
public class x implements View.OnApplyWindowInsetsListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f195280d;

    public x(y yVar) {
        this.f195280d = yVar;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        if (windowInsets == null) {
            return windowInsets;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseConversationUI", "OnApplyWindowInsetsListener %s", windowInsets);
        windowInsets.consumeSystemWindowInsets();
        y yVar = this.f195280d;
        yVar.f195307h.M6(yVar.f195305f, windowInsets.getSystemWindowInsetTop(), new Rect(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom()), yVar.f195306g);
        return windowInsets;
    }
}
