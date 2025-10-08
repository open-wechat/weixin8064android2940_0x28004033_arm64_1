package rd1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.plugin.appbrand.widget.actionbar.AppBrandTranslateLayout;

/* loaded from: classes8.dex */
public final class f0 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ AppBrandTranslateLayout f344402d;

    public f0(AppBrandTranslateLayout appBrandTranslateLayout) {
        this.f344402d = appBrandTranslateLayout;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f344402d.f85790i = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        b0 b0Var = this.f344402d.f85793o;
    }
}
