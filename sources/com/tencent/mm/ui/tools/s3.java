package com.tencent.mm.ui.tools;

import android.app.Activity;
import android.graphics.Insets;
import android.view.View;
import android.view.WindowInsets;
import java.util.Iterator;

/* loaded from: classes12.dex */
public final class s3 implements View.OnApplyWindowInsetsListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f197402d;

    public s3(Activity activity) {
        this.f197402d = activity;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View v16, WindowInsets insets) {
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(insets, "insets");
        boolean zIsVisible = insets.isVisible(WindowInsets.Type.ime());
        Insets insets2 = insets.getInsets(WindowInsets.Type.ime());
        kotlin.jvm.internal.o.f(insets2, "getInsets(...)");
        if (eo.e0.h()) {
            Insets insets3 = insets.getInsets(256);
            kotlin.jvm.internal.o.f(insets3, "getInsets(...)");
            insets2 = Insets.max(insets2, insets3);
            kotlin.jvm.internal.o.f(insets2, "max(...)");
            zIsVisible = zIsVisible || insets.isVisible(256);
        }
        Insets insets4 = insets2;
        Insets insets5 = insets.getInsets(WindowInsets.Type.navigationBars());
        kotlin.jvm.internal.o.f(insets5, "getInsets(...)");
        Insets insetsMax = Insets.max(Insets.subtract(insets4, insets5), Insets.NONE);
        kotlin.jvm.internal.o.f(insetsMax, "max(...)");
        int i16 = insetsMax.bottom - insetsMax.top;
        com.tencent.mm.sdk.platformtools.m2.j("KeyBoardHeightProviderUtil", "onApplyWindowInsets %s, %s, %s ,%s , %s, %s ,%s", insets4, Boolean.valueOf(insets.isVisible(WindowInsets.Type.ime())), Integer.valueOf(i16), this.f197402d, v16, insets, Integer.valueOf(v3.f197458b));
        v3 v3Var = v3.f197457a;
        Iterator it = v3.f197459c.iterator();
        while (it.hasNext()) {
            ((r3) it.next()).b(i16, zIsVisible);
        }
        return v3.f197458b == 1 ? v16.onApplyWindowInsets(insets) : WindowInsets.CONSUMED;
    }
}
