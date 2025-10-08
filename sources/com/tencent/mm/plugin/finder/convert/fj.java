package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* loaded from: classes.dex */
public final class fj implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f97787d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f97788e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f97789f;

    public fj(ViewGroup viewGroup, kotlin.jvm.internal.h0 h0Var, kotlin.jvm.internal.h0 h0Var2) {
        this.f97787d = viewGroup;
        this.f97788e = h0Var;
        this.f97789f = h0Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kotlin.jvm.internal.h0 h0Var = this.f97788e;
        this.f97787d.removeView((View) h0Var.f292782d);
        kotlin.jvm.internal.h0 h0Var2 = this.f97789f;
        ((FrameLayout) h0Var2.f292782d).getLayoutParams().height = -2;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 48;
        ((FrameLayout) h0Var2.f292782d).addView((View) h0Var.f292782d, layoutParams);
    }
}
