package ep2;

import android.animation.Animator;
import com.tencent.mm.plugin.finder.webview.ad.ScrollFrameLayout;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class q implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScrollFrameLayout f222999d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Runnable f223000e;

    public q(ScrollFrameLayout scrollFrameLayout, Runnable runnable) {
        this.f222999d = scrollFrameLayout;
        this.f223000e = runnable;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        StringBuilder sb6 = new StringBuilder("onAnimationCancel ");
        ScrollFrameLayout scrollFrameLayout = this.f222999d;
        sb6.append(scrollFrameLayout.getTranslationY());
        m2.j("Finder.WebViewFrameLayout", sb6.toString(), null);
        scrollFrameLayout.setAnimating(false);
        scrollFrameLayout.setMPointerTranslateY(0.0f);
        scrollFrameLayout.getClass();
        Runnable runnable = this.f223000e;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        StringBuilder sb6 = new StringBuilder("onAnimationEnd : ");
        ScrollFrameLayout scrollFrameLayout = this.f222999d;
        sb6.append(scrollFrameLayout.getTranslationY());
        m2.j("Finder.WebViewFrameLayout", sb6.toString(), null);
        scrollFrameLayout.setAnimating(false);
        scrollFrameLayout.setMPointerTranslateY(0.0f);
        scrollFrameLayout.e();
        Runnable runnable = this.f223000e;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        StringBuilder sb6 = new StringBuilder("onAnimationStart ");
        ScrollFrameLayout scrollFrameLayout = this.f222999d;
        sb6.append(scrollFrameLayout.getTranslationY());
        m2.j("Finder.WebViewFrameLayout", sb6.toString(), null);
        scrollFrameLayout.setAnimating(true);
        scrollFrameLayout.setMPointerTranslateY(0.0f);
        scrollFrameLayout.f();
    }
}
