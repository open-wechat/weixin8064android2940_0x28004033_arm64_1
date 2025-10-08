package l93;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.multitask.ui.floatball.MultiTaskNewFloatBallView;

/* loaded from: classes7.dex */
public final class e implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f296849d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f296850e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f296851f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f296852g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MultiTaskNewFloatBallView f296853h;

    public e(int i16, int i17, int i18, int i19, MultiTaskNewFloatBallView multiTaskNewFloatBallView) {
        this.f296849d = i16;
        this.f296850e = i17;
        this.f296851f = i18;
        this.f296852g = i19;
        this.f296853h = multiTaskNewFloatBallView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        int i16 = this.f296849d;
        int i17 = this.f296851f;
        MultiTaskNewFloatBallView.w(this.f296853h, i16 + ((int) (((this.f296850e * 1.0f) - i16) * fFloatValue)), i17 + ((int) (((this.f296852g * 1.0f) - i17) * fFloatValue)), false, false, false, 16, null);
    }
}
