package h93;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import com.tencent.mm.plugin.multitask.ui.MultiTaskFloatBallView;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class f implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f260164d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f260165e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f260166f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f260167g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MultiTaskFloatBallView f260168h;

    public f(int i16, int i17, int i18, int i19, MultiTaskFloatBallView multiTaskFloatBallView) {
        this.f260164d = i16;
        this.f260165e = i17;
        this.f260166f = i18;
        this.f260167g = i19;
        this.f260168h = multiTaskFloatBallView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        int i16 = this.f260164d;
        int i17 = i16 + ((int) (((this.f260165e * 1.0f) - i16) * fFloatValue));
        int i18 = this.f260166f;
        int i19 = i18 + ((int) (((this.f260167g * 1.0f) - i18) * fFloatValue));
        int i26 = MultiTaskFloatBallView.E;
        MultiTaskFloatBallView multiTaskFloatBallView = this.f260168h;
        ViewGroup.LayoutParams layoutParams = multiTaskFloatBallView.getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int i27 = marginLayoutParams.leftMargin;
        int i28 = marginLayoutParams.topMargin;
        if (i27 == i17 && i28 == i19) {
            return;
        }
        marginLayoutParams.leftMargin = i17;
        marginLayoutParams.topMargin = i19;
        try {
            multiTaskFloatBallView.o(i17, i19, false, false);
        } catch (Throwable th6) {
            m2.n("MicroMsg.FloatBallView", th6, "updateBallPosition fail", new Object[0]);
        }
    }
}
