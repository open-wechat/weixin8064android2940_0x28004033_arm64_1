package rd1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.plugin.appbrand.widget.actionbar.AppBrandTranslateLayout;

/* loaded from: classes8.dex */
public final class c0 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ AppBrandTranslateLayout f344395d;

    public c0(AppBrandTranslateLayout appBrandTranslateLayout) {
        this.f344395d = appBrandTranslateLayout;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        int i16 = AppBrandTranslateLayout.f85784s;
        AppBrandTranslateLayout appBrandTranslateLayout = this.f344395d;
        appBrandTranslateLayout.e(-1);
        appBrandTranslateLayout.f85790i = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }
}
