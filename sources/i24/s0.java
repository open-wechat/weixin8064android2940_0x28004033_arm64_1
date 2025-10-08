package i24;

import com.tencent.mm.plugin.story.ui.view.StoryCommentView;

/* loaded from: classes4.dex */
public final class s0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ StoryCommentView f266460d;

    public s0(StoryCommentView storyCommentView) {
        this.f266460d = storyCommentView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StoryCommentView storyCommentView = this.f266460d;
        storyCommentView.f162071h.animate().cancel();
        storyCommentView.f162071h.animate().alpha(0.0f).withEndAction(new r0(storyCommentView)).start();
    }
}
