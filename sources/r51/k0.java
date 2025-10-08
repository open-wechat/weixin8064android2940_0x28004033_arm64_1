package r51;

import android.animation.Animator;

/* loaded from: classes11.dex */
public class k0 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h2 f342139d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f342140e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n1 f342141f;

    public k0(n1 n1Var, h2 h2Var, String str) {
        this.f342141f = n1Var;
        this.f342139d = h2Var;
        this.f342140e = str;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "MarkerTranslateAnimator onAnimationCancel", null);
        h2 h2Var = this.f342139d;
        if (h2Var != null) {
            h2Var.b();
        }
        synchronized (this.f342141f.f342224q) {
            this.f342141f.f342224q.remove(this.f342140e);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "MarkerTranslateAnimator onAnimationEnd", null);
        h2 h2Var = this.f342139d;
        if (h2Var != null) {
            h2Var.a(true);
        }
        synchronized (this.f342141f.f342224q) {
            this.f342141f.f342224q.remove(this.f342140e);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "MarkerTranslateAnimator onAnimationStart", null);
    }
}
