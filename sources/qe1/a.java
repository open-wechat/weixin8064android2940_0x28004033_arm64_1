package qe1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes8.dex */
public class a extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ Runnable f336006d;

    /* renamed from: e */
    public final /* synthetic */ Animator f336007e;

    /* renamed from: f */
    public final /* synthetic */ t f336008f;

    public a(t tVar, Runnable runnable, Animator animator) {
        this.f336008f = tVar;
        this.f336006d = runnable;
        this.f336007e = animator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        Runnable runnable = this.f336006d;
        if (runnable != null) {
            this.f336008f.post(runnable);
        }
        this.f336007e.removeListener(this);
    }
}
