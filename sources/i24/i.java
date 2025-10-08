package i24;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.PointF;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.story.ui.view.CommentItemView;
import com.tencent.mm.plugin.story.ui.view.CommentsContainer;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CommentItemView f266421d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CommentsContainer f266422e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x14.a f266423f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f266424g;

    public i(CommentItemView commentItemView, CommentsContainer commentsContainer, x14.a aVar, int i16) {
        this.f266421d = commentItemView;
        this.f266422e = commentsContainer;
        this.f266423f = aVar;
        this.f266424g = i16;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        CommentItemView commentItemView = this.f266421d;
        View maskView = commentItemView.getMaskView();
        CommentsContainer commentsContainer = this.f266422e;
        Context context = commentsContainer.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        commentsContainer.getClass();
        int color = context.getResources().getColor(R.color.f35363a3);
        int color2 = context.getResources().getColor(R.color.a7g);
        if (!commentsContainer.isUnread) {
            color = color2;
        }
        float fB = is4.a.b(context, 24);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(color);
        gradientDrawable.setCornerRadius(fB);
        maskView.setBackground(gradientDrawable);
        commentItemView.setVisibility(0);
        int measuredHeight = commentItemView.getMeasuredHeight();
        int paddingBottom = commentsContainer.getPaddingBottom();
        int i16 = this.f266424g;
        commentsContainer.f162009h = is4.a.c(commentsContainer.getContext(), i16 - paddingBottom) * 9;
        if (commentsContainer.f162009h <= 0) {
            commentsContainer.f162009h = 4000L;
        }
        long j16 = commentsContainer.f162009h;
        int paddingBottom2 = commentsContainer.getPaddingBottom();
        int i17 = i16 - (measuredHeight / 2);
        g gVar = new g(commentsContainer, this.f266423f, commentItemView);
        h hVar = new h(commentsContainer, commentItemView);
        commentItemView.f162003p = commentItemView.getMeasuredWidth();
        commentItemView.f162002o = commentItemView.getMeasuredHeight();
        commentItemView.getContentLayout().setVisibility(8);
        ViewGroup.LayoutParams layoutParams = commentItemView.getLayoutParams();
        int i18 = commentItemView.f162001n;
        layoutParams.height = i18;
        layoutParams.width = i18;
        commentItemView.setLayoutParams(layoutParams);
        m2.j("MicroMsg.CommentItemView", "LogStory: animation start " + i18 + ", " + commentItemView.f162003p + ' ' + commentItemView.f162002o, null);
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        h0Var.f292782d = gVar;
        c cVar = new c(new PointF(0.05f, 0.1f));
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        commentItemView.normalAnimator = valueAnimatorOfFloat;
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.setInterpolator(cVar);
        }
        ValueAnimator valueAnimator = commentItemView.normalAnimator;
        if (valueAnimator != null) {
            valueAnimator.setDuration(j16);
        }
        ValueAnimator valueAnimator2 = commentItemView.normalAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.addUpdateListener(new e(i17, paddingBottom2, commentItemView, 0.1f, h0Var, hVar));
        }
        ValueAnimator valueAnimator3 = commentItemView.normalAnimator;
        if (valueAnimator3 != null) {
            valueAnimator3.start();
        }
        commentsContainer.f162008g = (is4.a.c(commentsContainer.getContext(), measuredHeight) + 96) * 6;
        if (commentsContainer.f162007f == commentsContainer.f162006e.size() - 1) {
            long j17 = commentsContainer.f162009h;
            commentsContainer.f162008g = j17;
            commentsContainer.postDelayed(commentsContainer.f162015q, j17);
        }
        commentsContainer.postDelayed(commentsContainer.f162014p, commentsContainer.f162008g);
    }
}
