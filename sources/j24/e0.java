package j24;

import android.view.View;
import com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class e0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StoryGalleryView f276289d;

    public e0(StoryGalleryView storyGalleryView) {
        this.f276289d = storyGalleryView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        q14.h hVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/story/ui/view/gallery/StoryGalleryView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StoryGalleryView storyGalleryView = this.f276289d;
        if (storyGalleryView.f162215z.size() == 1 && ((ArrayList) storyGalleryView.f162215z.get(0)).isEmpty() && (hVar = storyGalleryView.C) != null) {
            hVar.Y0();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/story/ui/view/gallery/StoryGalleryView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
