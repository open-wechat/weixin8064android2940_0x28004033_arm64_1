package ef4;

import android.animation.ValueAnimator;
import android.view.View;
import com.tencent.mm.ui.o9;
import com.tencent.mm.ui.oj;

/* loaded from: classes3.dex */
public final class j0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f221011d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f221012e;

    public j0(p0 p0Var, com.tencent.mm.ui.widget.dialog.o3 o3Var) {
        this.f221011d = p0Var;
        this.f221012e = o3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator anim) {
        kotlin.jvm.internal.o.g(anim, "anim");
        if (o9.c(this.f221011d.f221050a) || oj.d0() || oj.c0() || !eo.h.a(30)) {
            return;
        }
        View view = this.f221012e.f198538g;
        Object animatedValue = anim.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        view.setPadding(0, 0, 0, ((Integer) animatedValue).intValue());
    }
}
