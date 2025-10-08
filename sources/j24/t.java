package j24;

import android.view.View;
import com.tencent.mm.plugin.story.ui.view.gallery.GalleryVerticalControlView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class t implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GalleryVerticalControlView f276411d;

    public t(GalleryVerticalControlView galleryVerticalControlView) {
        this.f276411d = galleryVerticalControlView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/story/ui/view/gallery/GalleryVerticalControlView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.a onAllFav = this.f276411d.getOnAllFav();
        if (onAllFav != null) {
            onAllFav.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/story/ui/view/gallery/GalleryVerticalControlView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
