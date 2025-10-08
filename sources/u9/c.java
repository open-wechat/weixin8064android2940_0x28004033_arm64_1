package u9;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.internal.VisibilityAwareImageButton;

/* loaded from: classes12.dex */
public class c extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public boolean f371554d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f371555e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f371556f;

    public c(l lVar, boolean z16, i iVar) {
        this.f371556f = lVar;
        this.f371555e = z16;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f371554d = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        l lVar = this.f371556f;
        lVar.f371568a = 0;
        lVar.f371569b = null;
        if (this.f371554d) {
            return;
        }
        VisibilityAwareImageButton visibilityAwareImageButton = lVar.f371586s;
        boolean z16 = this.f371555e;
        visibilityAwareImageButton.a(z16 ? 8 : 4, z16);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        l lVar = this.f371556f;
        lVar.f371586s.a(0, this.f371555e);
        lVar.f371568a = 1;
        lVar.f371569b = animator;
        this.f371554d = false;
    }
}
