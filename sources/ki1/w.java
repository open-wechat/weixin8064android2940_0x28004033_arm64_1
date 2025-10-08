package ki1;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.ball.view.ContentFloatBallView;

/* loaded from: classes7.dex */
public final class w implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f289877d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f289878e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f289879f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f289880g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ContentFloatBallView f289881h;

    public w(int i16, int i17, int i18, int i19, ContentFloatBallView contentFloatBallView) {
        this.f289877d = i16;
        this.f289878e = i17;
        this.f289879f = i18;
        this.f289880g = i19;
        this.f289881h = contentFloatBallView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        int i16 = this.f289877d;
        int i17 = this.f289879f;
        ContentFloatBallView.Q(this.f289881h, i16 + ((int) (((this.f289878e * 1.0f) - i16) * fFloatValue)), Integer.valueOf(i17 + ((int) (((this.f289880g * 1.0f) - i17) * fFloatValue))), false, false, true, false, 32, null);
    }
}
