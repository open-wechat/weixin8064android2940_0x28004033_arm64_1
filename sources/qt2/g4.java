package qt2;

import com.tencent.mm.plugin.gallery.model.GalleryItem$VideoMediaItem;
import com.tencent.mm.plugin.gallery.ui.ImagePreviewUI;

/* loaded from: classes10.dex */
public class g4 implements ft2.p2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GalleryItem$VideoMediaItem f339824a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ImagePreviewUI f339825b;

    public g4(ImagePreviewUI imagePreviewUI, GalleryItem$VideoMediaItem galleryItem$VideoMediaItem) {
        this.f339825b = imagePreviewUI;
        this.f339824a = galleryItem$VideoMediaItem;
    }

    @Override // ft2.p2
    public void a(ft2.q2 q2Var) {
        ImagePreviewUI imagePreviewUI = this.f339825b;
        if (q2Var.equals(imagePreviewUI.W.getTag())) {
            imagePreviewUI.W.setTag(null);
        }
        if (q2Var.f233501e != imagePreviewUI.f130184p.intValue()) {
            return;
        }
        imagePreviewUI.g7(imagePreviewUI.f130185p0, imagePreviewUI.h7(q2Var.f233500d, q2Var.f233504h, imagePreviewUI.f130185p0), this.f339824a);
        imagePreviewUI.T6();
    }
}
