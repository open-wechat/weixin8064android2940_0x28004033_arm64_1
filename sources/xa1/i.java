package xa1;

import android.animation.Animator;
import com.tencent.mm.plugin.appbrand.openmaterial.ui.hybrid.HybridOpenMaterialView;

/* loaded from: classes6.dex */
public class i implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f421821d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ HybridOpenMaterialView f421822e;

    public i(HybridOpenMaterialView hybridOpenMaterialView, boolean z16) {
        this.f421822e = hybridOpenMaterialView;
        this.f421821d = z16;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f421822e.E = false;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        HybridOpenMaterialView hybridOpenMaterialView = this.f421822e;
        hybridOpenMaterialView.E = false;
        hybridOpenMaterialView.C = this.f421821d;
        hybridOpenMaterialView.A = hybridOpenMaterialView.f81231d.getTranslationY();
        float f16 = hybridOpenMaterialView.A;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f421822e.E = true;
    }
}
