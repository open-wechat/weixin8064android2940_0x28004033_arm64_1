package j55;

import android.animation.ValueAnimator;
import com.tencent.mm.ui.widget.cropview.CropLayout;

/* loaded from: classes3.dex */
public final class t implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CropLayout f277394d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f277395e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f277396f;

    public t(CropLayout cropLayout, float f16, float f17) {
        this.f277394d = cropLayout;
        this.f277395e = f16;
        this.f277396f = f17;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue("scale");
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        CropLayout cropLayout = this.f277394d;
        cropLayout.z(fFloatValue / cropLayout.getContentViewScale()[0], this.f277395e, this.f277396f);
    }
}
