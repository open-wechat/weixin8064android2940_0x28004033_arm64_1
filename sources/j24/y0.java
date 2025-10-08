package j24;

import com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView;

/* loaded from: classes4.dex */
public final class y0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StoryGalleryView f276449d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f276450e;

    public y0(StoryGalleryView storyGalleryView, int i16) {
        this.f276449d = storyGalleryView;
        this.f276450e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f276449d.f162211x.notifyItemChanged(this.f276450e);
    }
}
