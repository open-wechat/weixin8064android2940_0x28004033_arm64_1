package i24;

import com.tencent.mm.plugin.story.ui.view.StoryCommentView;

/* loaded from: classes4.dex */
public final class e1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ StoryCommentView f266399d;

    public e1(StoryCommentView storyCommentView) {
        this.f266399d = storyCommentView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StoryCommentView storyCommentView = this.f266399d;
        storyCommentView.f162067d.a();
        storyCommentView.f162067d.setAlpha(1.0f);
    }
}
