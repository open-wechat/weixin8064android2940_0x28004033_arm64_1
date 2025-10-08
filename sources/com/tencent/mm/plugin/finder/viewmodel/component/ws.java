package com.tencent.mm.plugin.finder.viewmodel.component;

import android.animation.Animator;
import android.widget.FrameLayout;

/* loaded from: classes2.dex */
public final class ws extends z22.z {

    /* renamed from: d */
    public final /* synthetic */ bu f128218d;

    /* renamed from: e */
    public final /* synthetic */ FrameLayout f128219e;

    /* renamed from: f */
    public final /* synthetic */ c75.s0 f128220f;

    /* renamed from: g */
    public final /* synthetic */ di5.a f128221g;

    public ws(bu buVar, FrameLayout frameLayout, c75.s0 s0Var, di5.a aVar) {
        this.f128218d = buVar;
        this.f128219e = frameLayout;
        this.f128220f = s0Var;
        this.f128221g = aVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        bu buVar = this.f128218d;
        es esVar = buVar.f125895i;
        if (esVar != null) {
            esVar.c(1.0f);
        }
        es esVar2 = buVar.f125895i;
        if (esVar2 != null) {
            esVar2.a(false);
        }
        this.f128219e.setVisibility(8);
        buVar.m4(this.f128220f, ks.f126921d);
        di5.a aVar = this.f128221g;
        if (aVar != null) {
            aVar.invoke();
        }
        bd0.r1 r1Var = buVar.f125893g;
        if (r1Var != null) {
            r1Var.a();
        }
        buVar.f125893g = null;
        buVar.f125894h = null;
    }
}
