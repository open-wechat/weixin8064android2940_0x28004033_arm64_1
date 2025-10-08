package i24;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import com.tencent.mm.plugin.story.ui.view.CommentItemView;

/* loaded from: classes4.dex */
public final class d implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CommentItemView f266388d;

    public d(CommentItemView commentItemView) {
        this.f266388d = commentItemView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        CommentItemView commentItemView = this.f266388d;
        ViewGroup.LayoutParams layoutParams = commentItemView.getLayoutParams();
        int i16 = commentItemView.f162001n;
        layoutParams.width = ((int) ((commentItemView.f162003p - i16) * fFloatValue)) + i16;
        layoutParams.height = i16 + ((int) ((commentItemView.f162002o - i16) * fFloatValue));
        commentItemView.setLayoutParams(layoutParams);
    }
}
