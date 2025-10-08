package j55;

import android.animation.ValueAnimator;
import com.tencent.mm.ui.widget.cropview.CropLayout;

/* loaded from: classes3.dex */
public final class w implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CropLayout f277399d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f277400e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f277401f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.e0 f277402g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.e0 f277403h;

    public w(CropLayout cropLayout, boolean z16, boolean z17, kotlin.jvm.internal.e0 e0Var, kotlin.jvm.internal.e0 e0Var2) {
        this.f277399d = cropLayout;
        this.f277400e = z16;
        this.f277401f = z17;
        this.f277402g = e0Var;
        this.f277403h = e0Var2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        CropLayout cropLayout = this.f277399d;
        k scaleType = cropLayout.getScaleType();
        k kVar = k.f277378e;
        boolean z16 = this.f277401f;
        boolean z17 = this.f277400e;
        if ((scaleType == kVar && !z17 && !z16) || (cropLayout.getScaleType() == k.f277377d && (!z17 || !z16))) {
            Object animatedValue = it.getAnimatedValue("scale");
            kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            cropLayout.J((((Float) animatedValue).floatValue() * 1.0f) / cropLayout.getContentViewScale()[0], cropLayout.getContentRectF().centerX(), cropLayout.getContentRectF().centerY());
        }
        Object animatedValue2 = it.getAnimatedValue("transX");
        kotlin.jvm.internal.o.e(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue2).floatValue();
        Object animatedValue3 = it.getAnimatedValue("transY");
        kotlin.jvm.internal.o.e(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue2 = ((Float) animatedValue3).floatValue();
        Object animatedValue4 = it.getAnimatedValue("edgeX");
        kotlin.jvm.internal.o.e(animatedValue4, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue3 = ((Float) animatedValue4).floatValue();
        Object animatedValue5 = it.getAnimatedValue("edgeY");
        kotlin.jvm.internal.o.e(animatedValue5, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue4 = ((Float) animatedValue5).floatValue();
        kotlin.jvm.internal.e0 e0Var = this.f277402g;
        float f16 = fFloatValue3 - e0Var.f292774d;
        kotlin.jvm.internal.e0 e0Var2 = this.f277403h;
        float f17 = fFloatValue4 - e0Var2.f292774d;
        cropLayout.K(z16 ? -f16 : -(fFloatValue - cropLayout.getContentRectF().centerX()), z17 ? -f17 : -(fFloatValue2 - cropLayout.getContentRectF().centerY()));
        e0Var.f292774d = fFloatValue3;
        e0Var2.f292774d = fFloatValue4;
    }
}
