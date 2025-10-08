package y62;

import android.animation.ValueAnimator;
import android.view.View;

/* loaded from: classes3.dex */
public final class wg implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ th f432067d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f432068e;

    public wg(th thVar, com.tencent.mm.ui.widget.dialog.o3 o3Var) {
        this.f432067d = thVar;
        this.f432068e = o3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator anim) {
        kotlin.jvm.internal.o.g(anim, "anim");
        if (com.tencent.mm.ui.o9.c(this.f432067d.B3()) || com.tencent.mm.ui.oj.d0() || com.tencent.mm.ui.oj.c0() || !eo.h.a(30)) {
            return;
        }
        View view = this.f432068e.f198538g;
        Object animatedValue = anim.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        view.setPadding(0, 0, 0, ((Integer) animatedValue).intValue());
    }
}
