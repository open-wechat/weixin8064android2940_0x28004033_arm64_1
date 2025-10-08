package rc2;

import android.animation.Animator;
import android.content.res.AssetManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes3.dex */
public final class c1 implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ e1 f344164d;

    public c1(e1 e1Var) {
        this.f344164d = e1Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        e1 e1Var = this.f344164d;
        e1Var.n().setAlpha(0.0f);
        e1Var.n().setVisibility(0);
        if (e1Var.n().f()) {
            return;
        }
        MMPAGView mMPAGViewN = e1Var.n();
        AssetManager assets = a3.f181960a.getResources().getAssets();
        kotlin.jvm.internal.o.f(assets, "getAssets(...)");
        mMPAGViewN.k(assets, e1Var.f344188s);
        e1Var.n().setProgress(0.0d);
        e1Var.n().d();
        e1Var.n().setRepeatCount(0);
        e1Var.n().g();
    }
}
