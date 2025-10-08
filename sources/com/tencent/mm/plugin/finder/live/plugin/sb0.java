package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class sb0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xb0 f108247d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v40 f108248e;

    public sb0(xb0 xb0Var, v40 v40Var) {
        this.f108247d = xb0Var;
        this.f108248e = v40Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xb0 xb0Var = this.f108247d;
        ViewGroup.LayoutParams layoutParams = xb0Var.f3734d.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        v40 v40Var = this.f108248e;
        if (v40Var.u0() == 0) {
            int i16 = ah0.v.s(v40Var.f3734d)[1];
            int height = ah0.v.s(xb0Var.f3734d)[1] + xb0Var.f3734d.getHeight();
            if (height > i16) {
                marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, height - i16);
            }
        } else {
            marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, 0);
        }
        xb0Var.f3734d.setLayoutParams(marginLayoutParams);
    }
}
