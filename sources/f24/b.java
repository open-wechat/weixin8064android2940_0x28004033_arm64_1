package f24;

import com.tencent.mm.plugin.story.ui.StoryBrowseUI;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes4.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StoryBrowseUI f225735d;

    public b(StoryBrowseUI storyBrowseUI) {
        this.f225735d = storyBrowseUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        new q3().post(new a(this.f225735d));
    }
}
