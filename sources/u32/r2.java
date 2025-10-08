package u32;

import android.animation.Animator;
import android.view.ViewGroup;

/* loaded from: classes2.dex */
public final class r2 extends z22.z {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f369472d;

    public r2(ViewGroup viewGroup) {
        this.f369472d = viewGroup;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        ViewGroup viewGroup = this.f369472d;
        viewGroup.setAlpha(1.0f);
        viewGroup.setTranslationY(0.0f);
    }
}
