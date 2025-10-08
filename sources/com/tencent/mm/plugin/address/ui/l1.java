package com.tencent.mm.plugin.address.ui;

import android.view.View;
import android.view.WindowInsets;

/* loaded from: classes10.dex */
public final class l1 implements View.OnApplyWindowInsetsListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m1 f70204d;

    public l1(m1 m1Var) {
        this.f70204d = m1Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View v16, WindowInsets insets) {
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(insets, "insets");
        View view = this.f70204d.f341333g;
        if (view != null) {
            view.setPadding(insets.getSystemWindowInsetLeft(), 0, insets.getSystemWindowInsetRight(), 0);
        }
        return insets;
    }
}
