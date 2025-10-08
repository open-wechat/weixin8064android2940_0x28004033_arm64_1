package j24;

import android.view.View;
import com.tencent.mm.plugin.story.ui.view.gallery.GalleryVerticalControlView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class r implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ GalleryVerticalControlView f276406d;

    public r(GalleryVerticalControlView galleryVerticalControlView) {
        this.f276406d = galleryVerticalControlView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/story/ui/view/gallery/GalleryVerticalControlView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.a onClose = this.f276406d.getOnClose();
        if (onClose != null) {
            onClose.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/story/ui/view/gallery/GalleryVerticalControlView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
