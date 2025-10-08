package wu3;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.OverScrollRecyclerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;

/* loaded from: classes4.dex */
public final class f1 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f417367d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f417368e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f417369f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h1 f417370g;

    public f1(kotlin.jvm.internal.h0 h0Var, kotlin.jvm.internal.h0 h0Var2, kotlin.jvm.internal.h0 h0Var3, h1 h1Var) {
        this.f417367d = h0Var;
        this.f417368e = h0Var2;
        this.f417369f = h0Var3;
        this.f417370g = h1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator anim) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic$startAnim$1");
        kotlin.jvm.internal.o.g(anim, "anim");
        Object animatedValue = anim.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        kotlin.jvm.internal.h0 h0Var = this.f417367d;
        float fCeil = (float) Math.ceil(((s) h0Var.f292782d).b() - ((((s) h0Var.f292782d).b() - ((s) h0Var.f292782d).a()) * fFloatValue));
        kotlin.jvm.internal.h0 h0Var2 = this.f417368e;
        ViewGroup.LayoutParams layoutParams = ((RoundedCornerFrameLayout) h0Var2.f292782d).getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = (int) fCeil;
        }
        ((RoundedCornerFrameLayout) h0Var2.f292782d).setLayoutParams(layoutParams);
        OverScrollRecyclerView overScrollRecyclerView = (OverScrollRecyclerView) this.f417369f.f292782d;
        s sVar = (s) h0Var.f292782d;
        SnsMethodCalculate.markStartTimeMs("access$getInitTranslationX", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
        h1 h1Var = this.f417370g;
        h1Var.getClass();
        SnsMethodCalculate.markStartTimeMs("getInitTranslationX", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
        int iA = (h1Var.f417403q - sVar.a()) - h1Var.f417397k;
        SnsMethodCalculate.markEndTimeMs("getInitTranslationX", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
        SnsMethodCalculate.markEndTimeMs("access$getInitTranslationX", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
        overScrollRecyclerView.setTranslationX(iA * (1 - fFloatValue));
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic$startAnim$1");
    }
}
