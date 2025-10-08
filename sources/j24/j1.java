package j24;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes4.dex */
public final class j1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StoryGalleryView f276329d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f276330e;

    public j1(StoryGalleryView storyGalleryView, int i16) {
        this.f276329d = storyGalleryView;
        this.f276330e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StoryGalleryView storyGalleryView = this.f276329d;
        int i16 = storyGalleryView.f162208u;
        if (i16 == -1 || i16 >= storyGalleryView.f162215z.size()) {
            return;
        }
        int size = ((ArrayList) storyGalleryView.f162215z.get(storyGalleryView.f162208u)).size();
        int i17 = this.f276330e;
        if (i17 < size) {
            int i18 = StoryGalleryView.f162191l1;
            int i19 = storyGalleryView.f162208u;
            storyGalleryView.f162215z.size();
            ((ArrayList) storyGalleryView.f162215z.get(storyGalleryView.f162208u)).size();
            Objects.toString(storyGalleryView.f162202p);
            RecyclerView recyclerView = storyGalleryView.f162202p;
            if (recyclerView != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i17));
                Collections.reverse(arrayList);
                ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/story/ui/view/gallery/StoryGalleryView$setCurrentHItem$1", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
                recyclerView.Z0(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(recyclerView, "com/tencent/mm/plugin/story/ui/view/gallery/StoryGalleryView$setCurrentHItem$1", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
            }
        }
    }
}
