package i24;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.ViewGroup;
import com.tencent.mm.plugin.story.ui.view.CommentItemView;

/* loaded from: classes4.dex */
public final class e implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f266393d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f266394e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ CommentItemView f266395f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f266396g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.a f266397h;

    public e(int i16, int i17, CommentItemView commentItemView, float f16, kotlin.jvm.internal.h0 h0Var, di5.a aVar) {
        this.f266393d = i16;
        this.f266394e = i17;
        this.f266395f = commentItemView;
        this.f266396g = h0Var;
        this.f266397h = aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        long j16;
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        int i16 = (int) ((this.f266393d - this.f266394e) * (1 - fFloatValue));
        float f16 = i16;
        CommentItemView commentItemView = this.f266395f;
        commentItemView.setTranslationY(f16);
        if (fFloatValue < 0.1f) {
            float f17 = fFloatValue / 0.1f;
            commentItemView.setScaleX(f17);
            commentItemView.setScaleY(f17);
            commentItemView.setAlpha((f17 * 0.5f) + 0.5f);
        } else {
            commentItemView.setScaleX(1.0f);
            commentItemView.setScaleY(1.0f);
            commentItemView.setAlpha(1.0f);
            kotlin.jvm.internal.h0 h0Var = this.f266396g;
            di5.a aVar = (di5.a) h0Var.f292782d;
            if (aVar != null) {
                aVar.invoke();
            }
            h0Var.f292782d = null;
            if (!commentItemView.f162000m) {
                commentItemView.f162000m = true;
                if (commentItemView.com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever.METADATA_KEY_COMMENT java.lang.String.f419403g) {
                    ViewGroup.LayoutParams layoutParams = commentItemView.getLayoutParams();
                    layoutParams.width = commentItemView.f162003p;
                    layoutParams.height = commentItemView.f162002o;
                    commentItemView.setLayoutParams(layoutParams);
                    j16 = 0;
                } else {
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat.addUpdateListener(new d(commentItemView));
                    j16 = 300;
                    valueAnimatorOfFloat.setDuration(300L);
                    valueAnimatorOfFloat.start();
                }
                commentItemView.getContentLayout().setVisibility(0);
                commentItemView.getContentLayout().setAlpha(0.0f);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(commentItemView.getContentLayout(), "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat.setStartDelay(j16);
                objectAnimatorOfFloat.setDuration(100L);
                objectAnimatorOfFloat.start();
            }
        }
        if (i16 < 100) {
            commentItemView.setAlpha(f16 / 100.0f);
        }
        if (commentItemView.getAlpha() < 0.05f) {
            ValueAnimator normalAnimator = commentItemView.getNormalAnimator();
            if (normalAnimator != null) {
                normalAnimator.removeAllUpdateListeners();
            }
            di5.a aVar2 = this.f266397h;
            if (aVar2 != null) {
                aVar2.invoke();
            }
        }
    }
}
