package jk2;

import android.animation.Animator;
import android.view.ViewGroup;
import android.widget.LinearLayout;

/* loaded from: classes2.dex */
public final class e0 extends z22.z {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f280552d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f280553e;

    public e0(ViewGroup viewGroup, LinearLayout linearLayout) {
        this.f280552d = viewGroup;
        this.f280553e = linearLayout;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f280552d.removeView(this.f280553e);
    }
}
