package qt2;

import com.tencent.mm.plugin.gallery.model.GalleryItem$AlbumItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.gallery.ui.ImageFolderMgrView;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.Objects;

/* loaded from: classes10.dex */
public class n1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public int f339948d;

    /* renamed from: e, reason: collision with root package name */
    public WeakReference f339949e;

    /* renamed from: f, reason: collision with root package name */
    public GalleryItem$MediaItem f339950f;

    public n1(p0 p0Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        LinkedList linkedList;
        WeakReference weakReference = this.f339949e;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        ImageFolderMgrView imageFolderMgrView = (ImageFolderMgrView) this.f339949e.get();
        GalleryItem$MediaItem galleryItem$MediaItem = this.f339950f;
        int i16 = this.f339948d;
        imageFolderMgrView.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageFolderMgrView", "checkFolderAlbumCount: count=%d", Integer.valueOf(i16));
        a2 a2Var = imageFolderMgrView.f130166i;
        if (x8.K0(a2Var.f339721f) || (linkedList = a2Var.f339720e) == null || linkedList.size() == 0) {
            Objects.toString(a2Var.f339720e);
            return;
        }
        for (int i17 = 0; i17 < a2Var.f339720e.size(); i17++) {
            GalleryItem$AlbumItem galleryItem$AlbumItem = (GalleryItem$AlbumItem) a2Var.f339720e.get(i17);
            if (galleryItem$AlbumItem != null && !galleryItem$AlbumItem.f130034m && !galleryItem$AlbumItem.f130035n && a2Var.f339721f.equals(galleryItem$AlbumItem.f130028d)) {
                if (i16 != galleryItem$AlbumItem.f130030f) {
                    galleryItem$AlbumItem.f130030f = i16;
                }
                galleryItem$AlbumItem.f130036o = false;
                if (galleryItem$MediaItem != null && galleryItem$AlbumItem.f130033i != null && !x8.K0(galleryItem$MediaItem.n()) && !galleryItem$AlbumItem.m().equals(galleryItem$MediaItem.n())) {
                    galleryItem$AlbumItem.f130033i.f130046g = galleryItem$MediaItem.n();
                }
                a2Var.notifyDataSetChanged();
                return;
            }
        }
    }
}
