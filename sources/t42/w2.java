package t42;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes2.dex */
public final class w2 extends z22.z {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z2 f361336d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f361337e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f361338f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f361339g;

    public w2(z2 z2Var, float f16, View view, View view2) {
        this.f361336d = z2Var;
        this.f361337e = f16;
        this.f361338f = view;
        this.f361339g = view2;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        z2 z2Var = this.f361336d;
        ViewGroup viewGroup = z2Var.f361396w;
        if (viewGroup != null) {
            viewGroup.post(new v2(z2Var, this.f361337e, this.f361338f, this.f361339g));
        }
    }
}
