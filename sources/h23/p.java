package h23;

import android.animation.Animator;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public final class p implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ WeakReference f258508d;

    /* renamed from: e */
    public final /* synthetic */ WeakReference f258509e;

    public p(WeakReference weakReference, WeakReference weakReference2) {
        this.f258508d = weakReference;
        this.f258509e = weakReference2;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        k kVar;
        kotlin.jvm.internal.o.g(animation, "animation");
        s sVar = (s) this.f258508d.get();
        if (sVar == null || (kVar = (k) this.f258509e.get()) == null || sVar.f258529p) {
            return;
        }
        s.a(sVar, kVar);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }
}
