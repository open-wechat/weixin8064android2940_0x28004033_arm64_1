package j24;

import com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView;

/* loaded from: classes4.dex */
public final class x0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ StoryGalleryView f276445d;

    /* renamed from: e */
    public final /* synthetic */ int f276446e;

    public x0(StoryGalleryView storyGalleryView, int i16) {
        this.f276445d = storyGalleryView;
        this.f276446e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f276445d.f162211x.notifyItemChanged(this.f276446e);
    }
}
