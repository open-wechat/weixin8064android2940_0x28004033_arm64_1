package bo2;

import android.animation.Animator;
import com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout;
import z22.z;

/* loaded from: classes2.dex */
public final class u extends z {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderDraggableLayout f17228d;

    public u(FinderDraggableLayout finderDraggableLayout) {
        this.f17228d = finderDraggableLayout;
    }

    @Override // z22.z, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f17228d.setSettling(false);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        s sVar = s.f17224g;
        FinderDraggableLayout finderDraggableLayout = this.f17228d;
        finderDraggableLayout.setCurrentState(sVar);
        finderDraggableLayout.setSettling(false);
    }
}
