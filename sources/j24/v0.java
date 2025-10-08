package j24;

import com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView;

/* loaded from: classes4.dex */
public final class v0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StoryGalleryView f276432d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f276433e;

    public v0(StoryGalleryView storyGalleryView, int i16) {
        this.f276432d = storyGalleryView;
        this.f276433e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f276432d.f162211x.notifyItemChanged(this.f276433e);
    }
}
