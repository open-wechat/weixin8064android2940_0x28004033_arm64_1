package c92;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.finder.live.ktv.view.render.KtvRenderLayoutView;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public final class e implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f21033d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f21034e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ KtvRenderLayoutView f21035f;

    public e(float f16, float f17, KtvRenderLayoutView ktvRenderLayoutView) {
        this.f21033d = f16;
        this.f21034e = f17;
        this.f21035f = ktvRenderLayoutView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float f16 = this.f21034e;
        float f17 = this.f21033d;
        float f18 = f17 - (fFloatValue * (f17 - f16));
        KtvRenderLayoutView ktvRenderLayoutView = this.f21035f;
        ktvRenderLayoutView.f105802r.setTranslationY(f18);
        ktvRenderLayoutView.f105801q.setTranslationY(f18);
    }
}
