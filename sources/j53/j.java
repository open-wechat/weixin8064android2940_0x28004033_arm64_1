package j53;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import com.tencent.mm.plugin.media.view.gesture.PreviewGestureContainer;

/* loaded from: classes3.dex */
public final class j implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public float f277333d;

    /* renamed from: e */
    public float f277334e;

    /* renamed from: f */
    public final /* synthetic */ PreviewGestureContainer f277335f;

    /* renamed from: g */
    public final /* synthetic */ MotionEvent f277336g;

    /* renamed from: h */
    public final /* synthetic */ MotionEvent f277337h;

    public j(PreviewGestureContainer previewGestureContainer, MotionEvent motionEvent, MotionEvent motionEvent2) {
        this.f277335f = previewGestureContainer;
        this.f277336g = motionEvent;
        this.f277337h = motionEvent2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue("transX");
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        Object animatedValue2 = it.getAnimatedValue("transY");
        kotlin.jvm.internal.o.e(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue2 = ((Float) animatedValue2).floatValue();
        float f16 = this.f277333d - fFloatValue;
        float f17 = this.f277334e - fFloatValue2;
        int i16 = PreviewGestureContainer.f139813x1;
        this.f277335f.O(this.f277336g, this.f277337h, f16, f17);
        this.f277333d = fFloatValue;
        this.f277334e = fFloatValue2;
    }
}
