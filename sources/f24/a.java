package f24;

import com.tencent.mm.plugin.story.ui.StoryBrowseUI;

/* loaded from: classes4.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StoryBrowseUI f225734d;

    public a(StoryBrowseUI storyBrowseUI) {
        this.f225734d = storyBrowseUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = StoryBrowseUI.f161974i;
        StoryBrowseUI storyBrowseUI = this.f225734d;
        storyBrowseUI.K6(-1);
        storyBrowseUI.overridePendingTransition(0, 0);
    }
}
