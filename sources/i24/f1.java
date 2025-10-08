package i24;

import android.animation.ObjectAnimator;
import android.view.View;
import com.tencent.mm.plugin.story.ui.view.CommentItemView;
import com.tencent.mm.plugin.story.ui.view.StoryCommentView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class f1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ StoryCommentView f266403d;

    public f1(StoryCommentView storyCommentView) {
        this.f266403d = storyCommentView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StoryCommentView storyCommentView = this.f266403d;
        storyCommentView.f162069f.getClass();
        int[] iArr = StoryCommentView.N;
        m2.j("MicroMsg.StoryCommentView", "LogStory: comment recycler count is " + storyCommentView.f162068e.getChildCount(), null);
        int childCount = storyCommentView.f162068e.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = storyCommentView.f162068e.getChildAt(i16);
            if (childAt instanceof CommentItemView) {
                CommentItemView commentItemView = (CommentItemView) childAt;
                long childCount2 = (storyCommentView.f162068e.getChildCount() - i16) * 30;
                float fB = (r5 + 1) * is4.a.b(commentItemView.getContext(), 16);
                commentItemView.setAlpha(0.0f);
                commentItemView.setTranslationY(fB);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(commentItemView, "translationY", fB, 0.0f);
                objectAnimatorOfFloat.setDuration(150L);
                objectAnimatorOfFloat.setStartDelay(childCount2);
                objectAnimatorOfFloat.start();
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(commentItemView, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat2.setDuration(150L);
                objectAnimatorOfFloat2.setStartDelay(childCount2);
                objectAnimatorOfFloat2.start();
            }
        }
    }
}
