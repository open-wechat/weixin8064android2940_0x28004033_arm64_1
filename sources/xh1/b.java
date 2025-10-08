package xh1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes13.dex */
public final class b extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ boolean f423719d;

    /* renamed from: e */
    public final /* synthetic */ k f423720e;

    /* renamed from: f */
    public final /* synthetic */ int f423721f;

    /* renamed from: g */
    public final /* synthetic */ AnimatorListenerAdapter f423722g;

    /* renamed from: h */
    public final /* synthetic */ wt.y f423723h;

    public b(boolean z16, k kVar, int i16, AnimatorListenerAdapter animatorListenerAdapter, wt.y yVar) {
        this.f423719d = z16;
        this.f423720e = kVar;
        this.f423721f = i16;
        this.f423722g = animatorListenerAdapter;
        this.f423723h = yVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        zh1.x xVarH;
        zh1.x xVarH2;
        kotlin.jvm.internal.o.g(animation, "animation");
        boolean z16 = this.f423719d;
        k kVar = this.f423720e;
        if (!z16 && (xVarH2 = kVar.h()) != null) {
            xVarH2.d0(false);
        }
        if (this.f423721f != 1 && (xVarH = kVar.h()) != null) {
            xVarH.S(1.0f);
        }
        AnimatorListenerAdapter animatorListenerAdapter = this.f423722g;
        if (animatorListenerAdapter != null) {
            animatorListenerAdapter.onAnimationCancel(animation);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        zh1.x xVarH;
        zh1.x xVarH2;
        kotlin.jvm.internal.o.g(animation, "animation");
        boolean z16 = this.f423719d;
        k kVar = this.f423720e;
        if (!z16 && (xVarH2 = kVar.h()) != null) {
            xVarH2.d0(false);
        }
        if (this.f423721f != 1 && (xVarH = kVar.h()) != null) {
            xVarH.S(1.0f);
        }
        AnimatorListenerAdapter animatorListenerAdapter = this.f423722g;
        if (animatorListenerAdapter != null) {
            animatorListenerAdapter.onAnimationEnd(animation);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public void onAnimationPause(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        AnimatorListenerAdapter animatorListenerAdapter = this.f423722g;
        if (animatorListenerAdapter != null) {
            animatorListenerAdapter.onAnimationPause(animation);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        AnimatorListenerAdapter animatorListenerAdapter = this.f423722g;
        if (animatorListenerAdapter != null) {
            animatorListenerAdapter.onAnimationRepeat(animation);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public void onAnimationResume(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        AnimatorListenerAdapter animatorListenerAdapter = this.f423722g;
        if (animatorListenerAdapter != null) {
            animatorListenerAdapter.onAnimationResume(animation);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        zh1.x xVarH;
        zh1.x xVarH2;
        kotlin.jvm.internal.o.g(animation, "animation");
        k kVar = this.f423720e;
        boolean z16 = this.f423719d;
        if (!z16) {
            int i16 = this.f423721f;
            wt.y yVar = this.f423723h;
            if (i16 != 1) {
                zh1.x xVarH3 = kVar.h();
                if (xVarH3 != null) {
                    xVarH3.q(true);
                }
                zh1.x xVarH4 = kVar.h();
                if (xVarH4 != null) {
                    xVarH4.S(0.0f);
                }
                if (yVar.f416989l && (xVarH2 = kVar.h()) != null) {
                    xVarH2.F(true);
                }
            } else if (yVar.f416989l) {
                zh1.x xVarH5 = kVar.h();
                if (xVarH5 != null) {
                    xVarH5.F(false);
                }
            } else {
                zh1.x xVarH6 = kVar.h();
                if (xVarH6 != null) {
                    xVarH6.S(1.0f);
                }
                zh1.x xVarH7 = kVar.h();
                if (xVarH7 != null) {
                    xVarH7.q(false);
                }
            }
        }
        if (!z16 && (xVarH = kVar.h()) != null) {
            xVarH.d0(true);
        }
        AnimatorListenerAdapter animatorListenerAdapter = this.f423722g;
        if (animatorListenerAdapter != null) {
            animatorListenerAdapter.onAnimationStart(animation);
        }
    }
}
