package i24;

import com.tencent.mm.plugin.story.ui.view.StoryCommentView;

/* loaded from: classes4.dex */
public final class b1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ StoryCommentView f266379d;

    public b1(StoryCommentView storyCommentView) {
        this.f266379d = storyCommentView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StoryCommentView storyCommentView = this.f266379d;
        storyCommentView.f162068e.setVisibility(8);
        storyCommentView.f162068e.setAlpha(1.0f);
    }
}
