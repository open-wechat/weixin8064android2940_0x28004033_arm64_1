package qt2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.gallery.ui.ImagePreviewUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class x3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f340084d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y3 f340085e;

    public x3(y3 y3Var, String str) {
        this.f340085e = y3Var;
        this.f340084d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        y3 y3Var = this.f340085e;
        ImagePreviewUI imagePreviewUI = y3Var.f340100c;
        s2 s2Var = imagePreviewUI.f130176f;
        ArrayList arrayList = imagePreviewUI.f130178h;
        ArrayList arrayList2 = s2Var.f340012h;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        s2Var.h();
        s2Var.notifyDataSetChanged();
        ImagePreviewUI imagePreviewUI2 = y3Var.f340100c;
        b5 b5Var = (b5) imagePreviewUI2.f130177g.getAdapter();
        ArrayList arrayList3 = imagePreviewUI2.f130178h;
        ArrayList arrayList4 = b5Var.f339744h;
        arrayList4.clear();
        arrayList4.addAll(arrayList3);
        b5Var.notifyDataSetChanged();
        ArrayList<String> stringArrayListExtra = y3Var.f340098a.getStringArrayListExtra("preview_select_image_list");
        imagePreviewUI2.f130182n.clear();
        if (stringArrayListExtra != null) {
            imagePreviewUI2.f130182n.addAll(stringArrayListExtra);
        }
        imagePreviewUI2.C1.q0(imagePreviewUI2.R6());
        imagePreviewUI2.f130201x.setText(imagePreviewUI2.getContext().getString(R.string.f48032fj0));
        if (aw0.b3.s() && (((i16 = imagePreviewUI2.M) == 3 || i16 == 16) && imagePreviewUI2.f130189r)) {
            imagePreviewUI2.Y6();
        } else {
            imagePreviewUI2.f130204y.setVisibility(8);
        }
        if (!imagePreviewUI2.f130182n.contains(st2.a0.g(this.f340084d))) {
            imagePreviewUI2.E.performClick();
            return;
        }
        String stringExtra = imagePreviewUI2.getIntent().getStringExtra("GalleryUI_ToUser");
        GalleryItem$MediaItem galleryItem$MediaItemK = imagePreviewUI2.f130176f.k(imagePreviewUI2.f130184p.intValue());
        if (galleryItem$MediaItemK != null) {
            st2.a0.k(galleryItem$MediaItemK.f130047h, galleryItem$MediaItemK.f130043d, stringExtra, imagePreviewUI2.L || !imagePreviewUI2.f130189r, 0, true, galleryItem$MediaItemK);
            st2.a0.p(imagePreviewUI2, galleryItem$MediaItemK.f130047h, galleryItem$MediaItemK.f130043d, stringExtra, imagePreviewUI2.L || !imagePreviewUI2.f130189r, 0, true);
        }
    }
}
