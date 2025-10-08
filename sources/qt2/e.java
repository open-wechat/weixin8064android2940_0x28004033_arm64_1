package qt2;

import android.content.res.Resources;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class e implements e75.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f339787a;

    public e(a aVar) {
        this.f339787a = aVar;
    }

    @Override // e75.a
    public void a(int i16, boolean z16) throws Resources.NotFoundException {
        at2.n nVar = at2.m.f9124a;
        nVar.B.set(Boolean.TRUE);
        a aVar = this.f339787a;
        if (aVar.B) {
            z16 = !z16;
        }
        GalleryItem$MediaItem galleryItem$MediaItemA = aVar.A(i16);
        if (galleryItem$MediaItemA == null || x8.K0(galleryItem$MediaItemA.f130043d)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AlbumAdapter", "[onClick] null == item!", null);
            aVar.notifyItemChanged(i16);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AlbumAdapter", "click image path:" + galleryItem$MediaItemA.f130043d, null);
            if (aVar.f339701g.contains(galleryItem$MediaItemA) != z16) {
                aVar.M(i16, galleryItem$MediaItemA, null);
            }
        }
        nVar.B.set(Boolean.FALSE);
    }

    @Override // e75.a
    public boolean b(int i16) {
        return true;
    }

    @Override // e75.a
    public boolean c(int i16) {
        a aVar = this.f339787a;
        boolean zContains = aVar.f339701g.contains(aVar.A(i16));
        return aVar.B ? !zContains : zContains;
    }
}
