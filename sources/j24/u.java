package j24;

import android.view.View;
import com.tencent.mm.plugin.story.ui.view.gallery.GalleryVerticalControlView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class u implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ GalleryVerticalControlView f276413d;

    public u(GalleryVerticalControlView galleryVerticalControlView) {
        this.f276413d = galleryVerticalControlView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/story/ui/view/gallery/GalleryVerticalControlView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.a onClickRangeIcon = this.f276413d.getOnClickRangeIcon();
        if (onClickRangeIcon != null) {
            onClickRangeIcon.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/story/ui/view/gallery/GalleryVerticalControlView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
