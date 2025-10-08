package eo3;

import android.animation.Animator;
import kotlin.jvm.internal.m0;

/* loaded from: classes13.dex */
public final class i implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ k f222504d;

    public i(k kVar) {
        this.f222504d = kVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f222504d.f222522m = false;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        k kVar = this.f222504d;
        kVar.f222522m = false;
        d dVar = kVar.f222517h;
        if (dVar != null) {
            b bVar = ((a) dVar).f222482a;
            if (bVar.f222491m) {
                return;
            }
            m0.a(bVar.f222488g).remove(kVar);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        k kVar = this.f222504d;
        kVar.f222522m = true;
        d dVar = kVar.f222517h;
    }
}
