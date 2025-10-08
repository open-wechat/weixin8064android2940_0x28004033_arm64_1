package j24;

import com.tencent.mm.plugin.story.ui.view.gallery.GalleryRecyclerView;
import com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class k1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f276351d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ StoryGalleryView f276352e;

    public k1(int i16, StoryGalleryView storyGalleryView) {
        this.f276351d = i16;
        this.f276352e = storyGalleryView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = StoryGalleryView.f162191l1;
        StoryGalleryView storyGalleryView = this.f276352e;
        storyGalleryView.f162215z.size();
        int size = storyGalleryView.f162215z.size();
        int i17 = this.f276351d;
        if (i17 < size) {
            GalleryRecyclerView galleryRecyclerView = storyGalleryView.f162213y;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i17));
            Collections.reverse(arrayList);
            ie0.a.d(galleryRecyclerView, arrayList.toArray(), "com/tencent/mm/plugin/story/ui/view/gallery/StoryGalleryView$setCurrentVItem$1", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
            galleryRecyclerView.Z0(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(galleryRecyclerView, "com/tencent/mm/plugin/story/ui/view/gallery/StoryGalleryView$setCurrentVItem$1", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
        }
    }
}
