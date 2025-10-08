package xa1;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.appbrand.openmaterial.ui.hybrid.HybridOpenMaterialView;

/* loaded from: classes6.dex */
public class r implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HybridOpenMaterialView f421830d;

    public r(HybridOpenMaterialView hybridOpenMaterialView) {
        this.f421830d = hybridOpenMaterialView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        HybridOpenMaterialView hybridOpenMaterialView = this.f421830d;
        hybridOpenMaterialView.A = hybridOpenMaterialView.f81231d.getTranslationY();
        float f16 = hybridOpenMaterialView.A;
        hybridOpenMaterialView.c();
    }
}
