package ty3;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class c implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f368099d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FlexibleVideoView f368100e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f368101f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f368102g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f368103h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f368104i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f368105m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f368106n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f368107o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f368108p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f368109q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ g f368110r;

    public c(float f16, FlexibleVideoView flexibleVideoView, int i16, int i17, int i18, int i19, boolean z16, int i26, int i27, int i28, int i29, g gVar) {
        this.f368099d = f16;
        this.f368100e = flexibleVideoView;
        this.f368101f = i16;
        this.f368102g = i17;
        this.f368103h = i18;
        this.f368104i = i19;
        this.f368105m = z16;
        this.f368106n = i26;
        this.f368107o = i27;
        this.f368108p = i28;
        this.f368109q = i29;
        this.f368110r = gVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC$runEnterAnimation$1$onPreDraw$2");
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float f16 = 1;
        float f17 = this.f368099d;
        float f18 = 1.0f - fFloatValue;
        float f19 = f16 - ((f16 - f17) * f18);
        FlexibleVideoView flexibleVideoView = this.f368100e;
        flexibleVideoView.setScaleX(f19);
        flexibleVideoView.setScaleY(f19);
        float f26 = f16 - fFloatValue;
        flexibleVideoView.setTranslationX((this.f368101f - this.f368102g) * f26);
        flexibleVideoView.setTranslationY((this.f368103h - this.f368104i) * f26);
        if (this.f368105m) {
            int i16 = (int) (((((this.f368106n * f17) - this.f368107o) * f18) * (f16 / f19)) / 2);
            flexibleVideoView.setClipBounds(new Rect(i16, 0, flexibleVideoView.getWidth() - i16, flexibleVideoView.getHeight()));
        } else {
            int i17 = (int) (((((this.f368108p * f17) - this.f368109q) * f18) * (f16 / f19)) / 2);
            flexibleVideoView.setClipBounds(new Rect(0, i17, flexibleVideoView.getWidth(), flexibleVideoView.getHeight() - i17));
        }
        flexibleVideoView.setVisibility(0);
        AppCompatActivity activity = this.f368110r.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((h) d05.z.f207384a.a(activity).a(h.class)).B3(fFloatValue);
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC$runEnterAnimation$1$onPreDraw$2");
    }
}
