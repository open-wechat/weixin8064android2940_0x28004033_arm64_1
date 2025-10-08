package i24;

import android.animation.ObjectAnimator;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import com.tencent.mm.R;
import com.tencent.mm.plugin.story.ui.view.CommentItemView;
import com.tencent.mm.plugin.story.ui.view.CommentsContainer;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CommentsContainer f266404d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x14.a f266405e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ CommentItemView f266406f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(CommentsContainer commentsContainer, x14.a aVar, CommentItemView commentItemView) {
        super(0);
        this.f266404d = commentsContainer;
        this.f266405e = aVar;
        this.f266406f = commentItemView;
    }

    @Override // di5.a
    public Object invoke() {
        String str = this.f266404d.f162005d;
        StringBuilder sb6 = new StringBuilder("LogStory: comment appear ");
        x14.a aVar = this.f266405e;
        sb6.append(aVar.f419404h);
        m2.j(str, sb6.toString(), null);
        boolean z16 = aVar.f419404h;
        CommentItemView commentItemView = this.f266406f;
        if (z16) {
            commentItemView.getClass();
            aVar.f419404h = false;
        }
        if (aVar.f419402f) {
            Drawable background = commentItemView.getMaskView().getBackground();
            if (background instanceof GradientDrawable) {
                ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(background, "color", commentItemView.getResources().getColor(R.color.f35363a3), commentItemView.getContext().getResources().getColor(R.color.a7g));
                objectAnimatorOfInt.setEvaluator(new b());
                objectAnimatorOfInt.setStartDelay(400L);
                objectAnimatorOfInt.setDuration(2000L);
                objectAnimatorOfInt.start();
            }
            aVar.f419402f = false;
        }
        return oh5.f0.f319900a;
    }
}
