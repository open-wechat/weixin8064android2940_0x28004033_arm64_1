package pn2;

import android.animation.ValueAnimator;
import android.graphics.PathMeasure;
import com.tencent.mm.plugin.finder.feed.RoundLinearLayout;

/* loaded from: classes2.dex */
public final class d implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PathMeasure f328994d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float[] f328995e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RoundLinearLayout f328996f;

    public d(PathMeasure pathMeasure, float[] fArr, RoundLinearLayout roundLinearLayout) {
        this.f328994d = pathMeasure;
        this.f328995e = fArr;
        this.f328996f = roundLinearLayout;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animator) {
        kotlin.jvm.internal.o.g(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        PathMeasure pathMeasure = this.f328994d;
        float[] fArr = this.f328995e;
        pathMeasure.getPosTan(fFloatValue, fArr, null);
        float length = fFloatValue / (pathMeasure.getLength() * 0.5f);
        if (length < 0.0f) {
            length = 0.0f;
        }
        if (length > 1.0f) {
            length = 1.0f;
        }
        RoundLinearLayout roundLinearLayout = this.f328996f;
        roundLinearLayout.setScaleX(length);
        roundLinearLayout.setScaleY(length);
        roundLinearLayout.setX(fArr[0]);
        roundLinearLayout.setY(fArr[1]);
    }
}
