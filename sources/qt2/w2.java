package qt2;

import com.tencent.mm.plugin.gallery.model.GalleryItem$AlbumItem;
import com.tencent.mm.plugin.gallery.model.PrivateAlbumItem;
import com.tencent.mm.plugin.gallery.ui.ImageFolderMgrView;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class w2 implements ft2.j1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageFolderMgrView f340075d;

    public w2(ImageFolderMgrView imageFolderMgrView) {
        this.f340075d = imageFolderMgrView;
    }

    @Override // ft2.j1
    public void v6(LinkedList linkedList) {
        LinkedList linkedList2;
        Object[] objArr = new Object[1];
        objArr[0] = linkedList != null ? Integer.valueOf(linkedList.size()) : "res is null.";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageFolderMgrView", "onGetPrivateAlbum, %s.", objArr);
        ft2.w1 w1VarJ = ft2.p0.j();
        ImageFolderMgrView imageFolderMgrView = this.f340075d;
        w1VarJ.f233539b.remove(imageFolderMgrView.f130169o);
        if (linkedList == null || linkedList.size() <= 0) {
            return;
        }
        Iterator it = linkedList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            linkedList2 = imageFolderMgrView.f130170p;
            if (!zHasNext) {
                break;
            }
            GalleryItem$AlbumItem galleryItem$AlbumItem = (GalleryItem$AlbumItem) it.next();
            if (galleryItem$AlbumItem instanceof PrivateAlbumItem) {
                PrivateAlbumItem privateAlbumItem = (PrivateAlbumItem) galleryItem$AlbumItem;
                ft2.f2 f2Var = privateAlbumItem.f130063p.f233396h;
                if (f2Var == null ? false : f2Var.f233405d) {
                    imageFolderMgrView.f130171q = privateAlbumItem;
                } else {
                    linkedList2.add(privateAlbumItem);
                }
            }
        }
        Object[] objArr2 = new Object[2];
        objArr2[0] = Integer.valueOf(linkedList2.size());
        objArr2[1] = Boolean.valueOf(imageFolderMgrView.f130171q != null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageFolderMgrView", "filter res: %s. had favoriteAlbum: %s", objArr2);
        if (imageFolderMgrView.isInLayout()) {
            return;
        }
        if (imageFolderMgrView.f130171q != null || linkedList2.size() > 0) {
            ft2.p0.m().c(new z2(imageFolderMgrView));
        }
    }
}
