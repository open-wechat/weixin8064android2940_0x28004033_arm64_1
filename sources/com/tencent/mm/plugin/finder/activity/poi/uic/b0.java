package com.tencent.mm.plugin.finder.activity.poi.uic;

import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes2.dex */
public final class b0 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f96212d;

    public b0(u0 u0Var) {
        this.f96212d = u0Var;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        ViewTreeObserver viewTreeObserver;
        u0 u0Var = this.f96212d;
        View view = u0Var.D;
        kotlin.jvm.internal.o.d(view);
        float y16 = view.getY();
        kotlin.jvm.internal.o.d(u0Var.D);
        float height = y16 + r2.getHeight() + s65.x.a(u0Var.getContext(), 36.0f);
        if (!(u0Var.f96294v == height)) {
            u0Var.f96294v = height;
            di5.l lVar = u0Var.f96295w;
            if (lVar != null) {
                lVar.invoke(Float.valueOf(height));
            }
        }
        View view2 = u0Var.D;
        if (view2 == null || (viewTreeObserver = view2.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.removeOnGlobalLayoutListener(this);
    }
}
