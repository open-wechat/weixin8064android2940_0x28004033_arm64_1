package xa1;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.appbrand.openmaterial.ui.hybrid.HybridOpenMaterialView;

/* loaded from: classes6.dex */
public class h implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HybridOpenMaterialView f421820d;

    public h(HybridOpenMaterialView hybridOpenMaterialView) {
        this.f421820d = hybridOpenMaterialView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        HybridOpenMaterialView hybridOpenMaterialView = this.f421820d;
        hybridOpenMaterialView.f81231d.setTranslationY(fFloatValue);
        hybridOpenMaterialView.c();
    }
}
