package qt2;

import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class i0 implements f2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AlbumPreviewUI f339858d;

    public i0(AlbumPreviewUI albumPreviewUI) {
        this.f339858d = albumPreviewUI;
    }

    @Override // qt2.f2
    public void a(int i16, int i17, int i18, int i19) {
        boolean z16;
        int i26;
        AlbumPreviewUI albumPreviewUI = this.f339858d;
        GalleryItem$MediaItem galleryItem$MediaItemA = albumPreviewUI.f130129m.A(i17);
        int iX = i17 - albumPreviewUI.f130129m.x();
        if (galleryItem$MediaItemA == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AlbumPreviewUI", "onSelectItemChanged selectedCount:%s position:%s selectPosition:%s type:%s path:%s", Integer.valueOf(i16), Integer.valueOf(iX), Integer.valueOf(i18), Integer.valueOf(i19), galleryItem$MediaItemA.f130043d);
        if (i19 != 0) {
            z16 = true;
        } else if (galleryItem$MediaItemA.getType() != 1) {
            if (galleryItem$MediaItemA.getType() == 2 && !albumPreviewUI.X6(galleryItem$MediaItemA)) {
                albumPreviewUI.f130129m.J(galleryItem$MediaItemA);
                z16 = false;
            }
            z16 = true;
        } else if (albumPreviewUI.W6(galleryItem$MediaItemA)) {
            AlbumPreviewUI.O6(albumPreviewUI, galleryItem$MediaItemA);
            z16 = true;
        } else {
            albumPreviewUI.f130129m.J(galleryItem$MediaItemA);
            z16 = false;
        }
        if (z16) {
            AlbumPreviewUI albumPreviewUI2 = this.f339858d;
            albumPreviewUI2.l7(albumPreviewUI2.f130129m.f339701g, galleryItem$MediaItemA, iX, i18, i19 == 0);
        }
        if (aw0.b3.s() && (((i26 = albumPreviewUI.f130144u1) == 3 || i26 == 16) && albumPreviewUI.D)) {
            albumPreviewUI.t7();
        } else {
            albumPreviewUI.f130143u.setVisibility(8);
        }
        x8.L0(albumPreviewUI.f130129m.G());
    }
}
