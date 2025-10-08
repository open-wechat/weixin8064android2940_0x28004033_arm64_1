package fj3;

import android.animation.Animator;
import com.tencent.mm.plugin.recordvideo.ui.drawer.MMCustomDraggableLayout;

/* loaded from: classes6.dex */
public final class c extends a {

    /* renamed from: d */
    public final /* synthetic */ MMCustomDraggableLayout f229794d;

    public c(MMCustomDraggableLayout mMCustomDraggableLayout) {
        this.f229794d = mMCustomDraggableLayout;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f229794d.setSettling(false);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f229794d.setSettling(false);
    }
}
