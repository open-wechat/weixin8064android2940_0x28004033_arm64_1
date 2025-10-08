package j03;

import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class b implements e75.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f275295a;

    public b(n nVar) {
        this.f275295a = nVar;
    }

    @Override // e75.a
    public void a(int i16, boolean z16) {
        m2.j("LiteAppAlbumAdapter", "setSelected() called with: index = [" + i16 + "], selected = [" + z16 + "]", null);
        n nVar = this.f275295a;
        nVar.getClass();
        GalleryItem$MediaItem galleryItem$MediaItemX = nVar.x(i16);
        if (galleryItem$MediaItemX == null || x8.K0(galleryItem$MediaItemX.f130043d)) {
            m2.e("LiteAppAlbumAdapter", "[onClick] null == item!", null);
            nVar.notifyItemChanged(i16);
            return;
        }
        m2.j("LiteAppAlbumAdapter", "click image path:" + galleryItem$MediaItemX.f130043d, null);
        if (nVar.f275323g.contains(galleryItem$MediaItemX) == z16) {
            return;
        }
        nVar.F(i16, galleryItem$MediaItemX, null);
    }

    @Override // e75.a
    public boolean b(int i16) {
        return true;
    }

    @Override // e75.a
    public boolean c(int i16) {
        m2.j("LiteAppAlbumAdapter", "isSelected() called with: index = [" + i16 + "]", null);
        n nVar = this.f275295a;
        boolean zContains = nVar.f275323g.contains(nVar.x(i16));
        nVar.getClass();
        return zContains;
    }
}
