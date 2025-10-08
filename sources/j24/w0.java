package j24;

import com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView;

/* loaded from: classes4.dex */
public final class w0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StoryGalleryView f276437d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f276438e;

    public w0(StoryGalleryView storyGalleryView, int i16) {
        this.f276437d = storyGalleryView;
        this.f276438e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f276437d.f162211x.notifyItemChanged(this.f276438e);
    }
}
