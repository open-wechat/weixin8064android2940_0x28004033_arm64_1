package com.tencent.mm.plugin.appbrand.debugger.console;

import android.animation.Animator;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class u implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ v f73288d;

    public u(v vVar) {
        this.f73288d = vVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        m2.j("MicroMsg.AppBrand.ConsolePrintPanel", "onAnimationCancel#show", null);
        v vVar = this.f73288d;
        vVar.f73291f = false;
        di5.a aVar = vVar.f73289d;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        m2.j("MicroMsg.AppBrand.ConsolePrintPanel", "onAnimationEnd#show", null);
        v vVar = this.f73288d;
        vVar.f73291f = false;
        di5.a aVar = vVar.f73289d;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        m2.j("MicroMsg.AppBrand.ConsolePrintPanel", "onAnimationRepeat#show", null);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        m2.j("MicroMsg.AppBrand.ConsolePrintPanel", "onAnimationStart#show", null);
    }
}
