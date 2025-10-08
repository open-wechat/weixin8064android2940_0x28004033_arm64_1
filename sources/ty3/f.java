package ty3;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class f implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f368126d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f368127e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FlexibleVideoView f368128f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f368129g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f368130h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f368131i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f368132m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f368133n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f368134o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f368135p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f368136q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f368137r;

    public f(float f16, g gVar, FlexibleVideoView flexibleVideoView, int i16, int i17, int i18, int i19, boolean z16, int i26, int i27, int i28, int i29) {
        this.f368126d = f16;
        this.f368127e = gVar;
        this.f368128f = flexibleVideoView;
        this.f368129g = i16;
        this.f368130h = i17;
        this.f368131i = i18;
        this.f368132m = i19;
        this.f368133n = z16;
        this.f368134o = i26;
        this.f368135p = i27;
        this.f368136q = i28;
        this.f368137r = i29;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC$runExitAnimation$2");
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        SnsMethodCalculate.markStartTimeMs("access$getPreScale$p", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC");
        g gVar = this.f368127e;
        float f16 = gVar.f368150i;
        SnsMethodCalculate.markEndTimeMs("access$getPreScale$p", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC");
        float f17 = this.f368126d;
        float f18 = ((f16 - f17) * (1.0f - fFloatValue)) + f17;
        FlexibleVideoView flexibleVideoView = this.f368128f;
        flexibleVideoView.setScaleX(f18);
        flexibleVideoView.setScaleY(f18);
        SnsMethodCalculate.markStartTimeMs("access$getPreDeltaX$p", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC");
        int i16 = gVar.f368154p;
        SnsMethodCalculate.markEndTimeMs("access$getPreDeltaX$p", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC");
        float f19 = i16;
        float f26 = 1;
        float f27 = f26 - fFloatValue;
        flexibleVideoView.setTranslationX(((this.f368129g - this.f368130h) * fFloatValue) + (f19 * f27));
        SnsMethodCalculate.markStartTimeMs("access$getPreDeltaY$p", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC");
        int i17 = gVar.f368155q;
        SnsMethodCalculate.markEndTimeMs("access$getPreDeltaY$p", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC");
        flexibleVideoView.setTranslationY(((this.f368131i - this.f368132m) * fFloatValue) + (i17 * f27));
        if (this.f368133n) {
            int i18 = (int) (((((this.f368134o * f17) - this.f368135p) * fFloatValue) * (f26 / f18)) / 2);
            flexibleVideoView.setClipBounds(new Rect(i18, 0, flexibleVideoView.getWidth() - i18, flexibleVideoView.getHeight()));
        } else {
            int i19 = (int) (((((this.f368136q * f17) - this.f368137r) * fFloatValue) * (f26 / f18)) / 2);
            flexibleVideoView.setClipBounds(new Rect(0, i19, flexibleVideoView.getWidth(), flexibleVideoView.getHeight() - i19));
        }
        if (fFloatValue >= 0.95d) {
            FlexibleVideoView.r(this.f368128f, false, false, false, 6, null);
        }
        AppCompatActivity activity = gVar.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((h) d05.z.f207384a.a(activity).a(h.class)).B3(f27);
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC$runExitAnimation$2");
    }
}
