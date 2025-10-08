package u9;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes12.dex */
public class d extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f371557d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f371558e;

    public d(l lVar, boolean z16, i iVar) {
        this.f371558e = lVar;
        this.f371557d = z16;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        l lVar = this.f371558e;
        lVar.f371568a = 0;
        lVar.f371569b = null;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        l lVar = this.f371558e;
        lVar.f371586s.a(0, this.f371557d);
        lVar.f371568a = 2;
        lVar.f371569b = animator;
    }
}
