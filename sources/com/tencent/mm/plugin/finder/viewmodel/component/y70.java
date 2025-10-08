package com.tencent.mm.plugin.finder.viewmodel.component;

import android.animation.Animator;
import android.view.View;
import android.widget.FrameLayout;

/* loaded from: classes2.dex */
public final class y70 extends z22.z {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f80 f128374d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w70 f128375e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f128376f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f128377g;

    public y70(f80 f80Var, w70 w70Var, FrameLayout frameLayout, View view) {
        this.f128374d = f80Var;
        this.f128375e = w70Var;
        this.f128376f = frameLayout;
        this.f128377g = view;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        f80 f80Var = this.f128374d;
        bd bdVar = f80Var.f126324h;
        if (bdVar != null) {
            bdVar.c(1.0f);
        }
        bd bdVar2 = f80Var.f126324h;
        if (bdVar2 != null) {
            bdVar2.a(false);
        }
        z70.a(this.f128375e, f80Var, this.f128376f, this.f128377g);
    }
}
