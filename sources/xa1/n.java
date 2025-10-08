package xa1;

import android.animation.Animator;
import com.tencent.mm.plugin.appbrand.openmaterial.ui.hybrid.HybridOpenMaterialView;

/* loaded from: classes6.dex */
public class n implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HybridOpenMaterialView f421826d;

    public n(HybridOpenMaterialView hybridOpenMaterialView) {
        this.f421826d = hybridOpenMaterialView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f421826d.E = false;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        HybridOpenMaterialView hybridOpenMaterialView = this.f421826d;
        hybridOpenMaterialView.E = false;
        hybridOpenMaterialView.C = hybridOpenMaterialView.f81236i;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        HybridOpenMaterialView hybridOpenMaterialView = this.f421826d;
        hybridOpenMaterialView.E = true;
        t tVar = hybridOpenMaterialView.f81237m;
        if (tVar != null) {
            tVar.getClass();
        }
    }
}
