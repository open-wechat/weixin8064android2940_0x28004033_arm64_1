package i24;

import com.tencent.mm.plugin.story.ui.view.CommentsContainer;
import com.tencent.mm.plugin.story.ui.view.StoryCommentView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StoryCommentView f266482d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(StoryCommentView storyCommentView) {
        super(0);
        this.f266482d = storyCommentView;
    }

    @Override // di5.a
    public Object invoke() {
        int[] iArr = StoryCommentView.N;
        StringBuilder sb6 = new StringBuilder("itemContainer.onLoop callback currState:");
        StoryCommentView storyCommentView = this.f266482d;
        sb6.append(storyCommentView.f162081u);
        sb6.append(", itemContainer.isPause:");
        CommentsContainer commentsContainer = storyCommentView.f162067d;
        sb6.append(commentsContainer.isPause);
        sb6.append(' ');
        sb6.append(commentsContainer);
        m2.j("MicroMsg.StoryCommentView", sb6.toString(), null);
        CommentsContainer.d(commentsContainer, storyCommentView.f162079s.f441061g, false, 2, null);
        if (storyCommentView.f162081u == 2 && !commentsContainer.isPause) {
            commentsContainer.setOnLoop(null);
            commentsContainer.a();
            commentsContainer.b();
        }
        return oh5.f0.f319900a;
    }
}
