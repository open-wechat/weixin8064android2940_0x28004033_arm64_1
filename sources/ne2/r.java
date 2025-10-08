package ne2;

import android.animation.ValueAnimator;
import android.view.View;
import com.tencent.mm.ui.o9;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.v1;

/* loaded from: classes3.dex */
public final class r implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ w f310786d;

    /* renamed from: e */
    public final /* synthetic */ v1 f310787e;

    public r(w wVar, v1 v1Var) {
        this.f310786d = wVar;
        this.f310787e = v1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator anim) {
        kotlin.jvm.internal.o.g(anim, "anim");
        if (o9.c(this.f310786d.f111732d) || oj.d0() || !eo.h.a(30)) {
            return;
        }
        View view = this.f310787e.f198618f;
        Object animatedValue = anim.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        view.setPadding(0, 0, 0, ((Integer) animatedValue).intValue());
    }
}
