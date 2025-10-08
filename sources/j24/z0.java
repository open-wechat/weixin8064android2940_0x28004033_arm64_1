package j24;

import android.content.res.Resources;
import com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView;

/* loaded from: classes4.dex */
public final class z0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StoryGalleryView f276455d;

    public z0(StoryGalleryView storyGalleryView) {
        this.f276455d = storyGalleryView;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        this.f276455d.p();
    }
}
