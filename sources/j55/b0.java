package j55;

import android.animation.ValueAnimator;
import com.tencent.mm.ui.widget.cropview.CropLayout;

/* loaded from: classes3.dex */
public final class b0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CropLayout f277359d;

    public b0(CropLayout cropLayout) {
        this.f277359d = cropLayout;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue("scale");
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        Object animatedValue2 = it.getAnimatedValue("transX");
        kotlin.jvm.internal.o.e(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue2 = ((Float) animatedValue2).floatValue();
        Object animatedValue3 = it.getAnimatedValue("transY");
        kotlin.jvm.internal.o.e(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue3 = ((Float) animatedValue3).floatValue();
        CropLayout cropLayout = this.f277359d;
        cropLayout.getMatrixValues();
        float f16 = (fFloatValue * 1.0f) / cropLayout.getContentViewScale()[0];
        cropLayout.mainMatrix.postScale(f16, f16, 0.0f, 0.0f);
        cropLayout.w();
        float fCenterX = fFloatValue2 - cropLayout.getContentRectF().centerX();
        float fCenterY = fFloatValue3 - cropLayout.getContentRectF().centerY();
        if (!cropLayout.getOnlyNotifyCallbackWhenUserTouch()) {
            cropLayout.K(-fCenterX, -fCenterY);
            return;
        }
        cropLayout.mainMatrix.postTranslate(-(-fCenterX), -(-fCenterY));
        cropLayout.w();
    }
}
