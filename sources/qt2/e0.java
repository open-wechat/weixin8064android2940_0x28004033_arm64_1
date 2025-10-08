package qt2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$AlbumItem;
import com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI;

/* loaded from: classes10.dex */
public class e0 implements d3 {

    /* renamed from: a */
    public final /* synthetic */ AlbumPreviewUI f339788a;

    public e0(AlbumPreviewUI albumPreviewUI) {
        this.f339788a = albumPreviewUI;
    }

    public void a(boolean z16) {
        AlbumPreviewUI albumPreviewUI = this.f339788a;
        if (z16) {
            if (albumPreviewUI.T1) {
                albumPreviewUI.setSmartGalleryEntryVisibility(false);
                return;
            }
            return;
        }
        if (albumPreviewUI.T1 && !albumPreviewUI.f130137r.getSelectedAlbumName().equalsIgnoreCase(albumPreviewUI.getString(R.string.fih))) {
            albumPreviewUI.setSmartGalleryEntryVisibility(true);
        }
        GalleryItem$AlbumItem galleryItem$AlbumItem = albumPreviewUI.N1;
        if (galleryItem$AlbumItem != null) {
            if (albumPreviewUI.j7(galleryItem$AlbumItem).booleanValue()) {
                albumPreviewUI.playActionBarOperationAreaAnim();
            } else {
                albumPreviewUI.u7(albumPreviewUI.N1);
            }
        }
    }
}
