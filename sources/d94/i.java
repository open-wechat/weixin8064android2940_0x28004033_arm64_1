package d94;

import android.animation.Animator;
import com.tencent.mm.plugin.ting.view.TingPlayerDraggableLayout;

/* loaded from: classes14.dex */
public final class i extends a {

    /* renamed from: d */
    public final /* synthetic */ TingPlayerDraggableLayout f209283d;

    public i(TingPlayerDraggableLayout tingPlayerDraggableLayout) {
        this.f209283d = tingPlayerDraggableLayout;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f209283d.setSettling(false);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f209283d.setSettling(false);
    }
}
