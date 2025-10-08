package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;

/* loaded from: classes3.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ n0 f109192d;

    /* renamed from: e */
    public final /* synthetic */ di5.a f109193e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(n0 n0Var, di5.a aVar) {
        super(0);
        this.f109192d = n0Var;
        this.f109193e = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        n0 n0Var = this.f109192d;
        zd2.h hVarU1 = n0Var.u1();
        ViewParent parent = hVarU1 != null ? hVarU1.getParent() : null;
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(n0Var.u1());
        }
        zd2.h hVarU12 = n0Var.u1();
        if (hVarU12 != null) {
            hVarU12.setOnVideoSizeChange(n0Var.f107494u);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        zd2.h hVarU13 = n0Var.u1();
        FrameLayout frameLayout = n0Var.f107491r;
        frameLayout.addView(hVarU13, layoutParams);
        frameLayout.requestLayout();
        this.f109193e.invoke();
        return oh5.f0.f319900a;
    }
}
