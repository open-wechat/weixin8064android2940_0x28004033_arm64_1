package qt2;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.gallery.ui.ImagePreviewUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class l3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImagePreviewUI f339920d;

    public l3(ImagePreviewUI imagePreviewUI) {
        this.f339920d = imagePreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        int i16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/ui/ImagePreviewUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ImagePreviewUI imagePreviewUI = this.f339920d;
        String strI = imagePreviewUI.f130176f.i(imagePreviewUI.f130184p.intValue());
        if (x8.K0(strI) || !view.isEnabled()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ImagePreviewUI", "get path error, position %d", imagePreviewUI.f130184p);
            ie0.a.h(this, "com/tencent/mm/plugin/gallery/ui/ImagePreviewUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        imagePreviewUI.Z6(strI);
        GalleryItem$MediaItem galleryItem$MediaItemK = imagePreviewUI.f130176f.k(imagePreviewUI.f130184p.intValue());
        if (galleryItem$MediaItemK != null) {
            imagePreviewUI.o7(galleryItem$MediaItemK);
        }
        imagePreviewUI.f130201x.setText(imagePreviewUI.getContext().getString(R.string.f48032fj0));
        imagePreviewUI.C1.q0(imagePreviewUI.R6());
        at2.m.f9124a.c(strI, imagePreviewUI.getIntent().getIntExtra("select_type_tag", 3), imagePreviewUI.f130184p.intValue());
        if (aw0.b3.s() && (((i16 = imagePreviewUI.M) == 3 || i16 == 16) && imagePreviewUI.f130189r)) {
            imagePreviewUI.Y6();
        } else {
            imagePreviewUI.f130204y.setVisibility(8);
        }
        imagePreviewUI.L6(false);
        if (imagePreviewUI.L) {
            imagePreviewUI.C1.q3(imagePreviewUI.f130182n.size() != 0);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/gallery/ui/ImagePreviewUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
