package r51;

import android.animation.Animator;

/* loaded from: classes11.dex */
public class n0 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f342188d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n1 f342189e;

    public n0(n1 n1Var, String str) {
        this.f342189e = n1Var;
        this.f342188d = str;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        synchronized (this.f342189e.f342226r) {
            this.f342189e.f342226r.remove(this.f342188d);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        synchronized (this.f342189e.f342226r) {
            this.f342189e.f342226r.remove(this.f342188d);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
