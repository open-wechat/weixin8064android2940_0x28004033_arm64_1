package xa3;

import android.widget.ImageView;
import bv4.n0;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;

/* loaded from: classes10.dex */
public final class m implements n {

    /* renamed from: a, reason: collision with root package name */
    public final GalleryItem$MediaItem f421936a;

    public m(GalleryItem$MediaItem mediaItem) {
        kotlin.jvm.internal.o.g(mediaItem, "mediaItem");
        this.f421936a = mediaItem;
    }

    @Override // xa3.n
    public void b(ImageView thumbView, z10.a aVar) {
        kotlin.jvm.internal.o.g(thumbView, "thumbView");
        y10.j0 j0Var = (y10.j0) n0.c(y10.j0.class);
        GalleryItem$MediaItem galleryItem$MediaItem = this.f421936a;
        int type = galleryItem$MediaItem.getType();
        String strN = galleryItem$MediaItem.n();
        kotlin.jvm.internal.o.f(strN, "getThumbPath(...)");
        String str = galleryItem$MediaItem.f130043d;
        kotlin.jvm.internal.o.f(str, "getOriginalPath(...)");
        ((at2.i) j0Var).aa(thumbView, type, strN, str, galleryItem$MediaItem.f130047h, -1, aVar, galleryItem$MediaItem.f130048i);
    }
}
