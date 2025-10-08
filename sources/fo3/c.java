package fo3;

import android.animation.Animator;
import android.widget.LinearLayout;
import com.tencent.mm.plugin.scanner.ui.widget.BaseScrollTabView;

/* loaded from: classes12.dex */
public final class c implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f232372d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseScrollTabView f232373e;

    public c(di5.a aVar, BaseScrollTabView baseScrollTabView) {
        this.f232372d = aVar;
        this.f232373e = baseScrollTabView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f232372d.invoke();
        BaseScrollTabView baseScrollTabView = this.f232373e;
        baseScrollTabView.f150333m = -1;
        baseScrollTabView.f150334n = false;
        LinearLayout linearLayout = baseScrollTabView.f150327d;
        if (linearLayout == null) {
            kotlin.jvm.internal.o.o("container");
            throw null;
        }
        linearLayout.getTranslationX();
        if (baseScrollTabView.f150340t != 1) {
            baseScrollTabView.f150340t = 1;
            c2 c2Var = baseScrollTabView.f150339s;
            if (c2Var != null) {
                c2Var.a(1);
            }
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }
}
