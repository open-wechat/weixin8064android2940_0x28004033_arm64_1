package qt2;

import android.app.Activity;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$LivePhotoMediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.gallery.ui.ImagePreviewUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class p3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImagePreviewUI f339964d;

    public p3(ImagePreviewUI imagePreviewUI) {
        this.f339964d = imagePreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/ui/ImagePreviewUI$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ImagePreviewUI imagePreviewUI = this.f339964d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImagePreviewUI", "edit image path:%s mPosition:%s", imagePreviewUI.f130176f.i(imagePreviewUI.f130184p.intValue()), imagePreviewUI.f130184p);
        GalleryItem$MediaItem galleryItem$MediaItemK = imagePreviewUI.f130176f.k(imagePreviewUI.f130184p.intValue());
        if (galleryItem$MediaItemK != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImagePreviewUI", "[gotoPhotoEditUI] raw:%s orignal:%s", galleryItem$MediaItemK.f130044e, galleryItem$MediaItemK.f130043d);
            String str = galleryItem$MediaItemK.f130044e;
            imagePreviewUI.K1 = str;
            if (x8.K0(str) || imagePreviewUI.f130187q) {
                imagePreviewUI.K1 = galleryItem$MediaItemK.getType() == 6 ? galleryItem$MediaItemK.n() : galleryItem$MediaItemK.f130043d;
                imagePreviewUI.L1 = "";
            } else {
                imagePreviewUI.L1 = galleryItem$MediaItemK.getType() == 6 ? galleryItem$MediaItemK.n() : galleryItem$MediaItemK.f130043d;
            }
            rt2.i1 i1Var = imagePreviewUI.E1;
            k3$$l k3__l = new k3$$l(imagePreviewUI);
            i1Var.getClass();
            if (galleryItem$MediaItemK.getType() == 6) {
                GalleryItem$LivePhotoMediaItem galleryItem$LivePhotoMediaItem = (GalleryItem$LivePhotoMediaItem) galleryItem$MediaItemK;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImagePreviewLivePhotoEditUIC", "checkGoToEditPhoto is live state: " + galleryItem$LivePhotoMediaItem.f130039w + " isValid: " + galleryItem$LivePhotoMediaItem.D, null);
                if (galleryItem$LivePhotoMediaItem.D == 1 && ((i16 = galleryItem$LivePhotoMediaItem.f130039w) == 1 || i16 == 0)) {
                    Activity context = i1Var.getContext();
                    rt2.h1 h1Var = new rt2.h1(i1Var, galleryItem$LivePhotoMediaItem, k3__l);
                    kotlin.jvm.internal.o.g(context, "context");
                    tw4.e1.B(context, is4.a.r(context, R.string.f45948me3), "", is4.a.r(context, R.string.f45947me2), is4.a.r(context, R.string.f46319sg), false, h1Var, bt2.b.f17768d);
                } else {
                    i1Var.f349466d = true;
                    i1Var.f349467e = galleryItem$LivePhotoMediaItem;
                    int i17 = ImagePreviewUI.S1;
                    imagePreviewUI.U6(true);
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImagePreviewLivePhotoEditUIC", "checkGoToEditPhoto >> no live photo id: " + galleryItem$MediaItemK.f130047h, null);
                i1Var.f349466d = false;
                i1Var.f349467e = null;
                int i18 = ImagePreviewUI.S1;
                imagePreviewUI.U6(false);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImagePreviewUI", "[gotoPhotoEditUI] item == null mPosition:%s", imagePreviewUI.f130184p);
            imagePreviewUI.K1 = imagePreviewUI.f130176f.i(imagePreviewUI.f130184p.intValue());
            long jIntValue = imagePreviewUI.f130184p.intValue();
            String str2 = imagePreviewUI.K1;
            GalleryItem$MediaItem galleryItem$MediaItemB = GalleryItem$MediaItem.b(1, jIntValue, str2, str2, "edit");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(galleryItem$MediaItemB);
            ft2.p0.o(arrayList2);
            imagePreviewUI.U6(false);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/gallery/ui/ImagePreviewUI$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
