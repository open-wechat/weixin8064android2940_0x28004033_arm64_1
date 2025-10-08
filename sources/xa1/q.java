package xa1;

import android.animation.Animator;
import com.tencent.mm.plugin.appbrand.openmaterial.ui.hybrid.HybridOpenMaterialView;
import rd5.t0;

/* loaded from: classes6.dex */
public class q implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HybridOpenMaterialView f421829d;

    public q(HybridOpenMaterialView hybridOpenMaterialView) {
        this.f421829d = hybridOpenMaterialView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f421829d.E = false;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        HybridOpenMaterialView hybridOpenMaterialView = this.f421829d;
        hybridOpenMaterialView.E = false;
        hybridOpenMaterialView.C = false;
        ((t0) t0.f344539d).B(new p(this));
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f421829d.E = true;
    }
}
