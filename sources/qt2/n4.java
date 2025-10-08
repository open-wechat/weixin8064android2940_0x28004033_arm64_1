package qt2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.gallery.ui.ImagePreviewUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class n4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImagePreviewUI f339956d;

    public n4(ImagePreviewUI imagePreviewUI) {
        this.f339956d = imagePreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i16;
        b5 b5Var;
        int i17;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/ui/ImagePreviewUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ImagePreviewUI imagePreviewUI = this.f339956d;
        boolean z16 = !imagePreviewUI.f130189r;
        imagePreviewUI.f130189r = z16;
        if (z16) {
            imagePreviewUI.k7(true);
            if (imagePreviewUI.f130182n.size() == 0 && !aw0.b3.s()) {
                imagePreviewUI.E.performClick();
            }
            if (aw0.b3.s() && (((i17 = imagePreviewUI.M) == 3 || i17 == 16) && imagePreviewUI.f130189r)) {
                imagePreviewUI.L6(true);
                imagePreviewUI.C1.q0(imagePreviewUI.R6());
                imagePreviewUI.Y6();
            } else {
                imagePreviewUI.f130204y.setVisibility(8);
            }
        } else {
            imagePreviewUI.k7(false);
            imagePreviewUI.f130204y.setVisibility(8);
            imagePreviewUI.O6(true);
        }
        imagePreviewUI.f130201x.setText(imagePreviewUI.getContext().getString(R.string.f48032fj0));
        GalleryItem$MediaItem galleryItem$MediaItemK = imagePreviewUI.f130176f.k(imagePreviewUI.f130184p.intValue());
        if (galleryItem$MediaItemK != null) {
            imagePreviewUI.o7(galleryItem$MediaItemK);
        }
        if (aw0.b3.s() && (((i16 = imagePreviewUI.M) == 3 || i16 == 16) && (b5Var = (b5) imagePreviewUI.f130177g.getAdapter()) != null)) {
            b5Var.f339748o = imagePreviewUI.f130189r;
            b5Var.notifyDataSetChanged();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/gallery/ui/ImagePreviewUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
