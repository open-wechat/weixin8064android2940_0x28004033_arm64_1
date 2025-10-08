package xa1;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.appbrand.openmaterial.ui.hybrid.HybridOpenMaterialView;

/* loaded from: classes6.dex */
public class o implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HybridOpenMaterialView f421827d;

    public o(HybridOpenMaterialView hybridOpenMaterialView) {
        this.f421827d = hybridOpenMaterialView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        HybridOpenMaterialView hybridOpenMaterialView = this.f421827d;
        hybridOpenMaterialView.A = hybridOpenMaterialView.f81231d.getTranslationY();
        hybridOpenMaterialView.c();
    }
}
