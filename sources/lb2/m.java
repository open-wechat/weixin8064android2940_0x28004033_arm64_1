package lb2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import tw4.d5;

/* loaded from: classes3.dex */
public final class m extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f297371d;

    public m(s sVar) {
        this.f297371d = sVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        s sVar = this.f297371d;
        if (((d5) ((oh5.n) sVar.f297380i).getValue()).isShowing()) {
            ((d5) ((oh5.n) sVar.f297380i).getValue()).dismiss();
        }
        sVar.c();
    }
}
