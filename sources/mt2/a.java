package mt2;

import com.tencent.mm.plugin.gallery.model.GalleryItem$AlbumItem;
import di5.p;
import ft2.j1;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import ph5.n0;

/* loaded from: classes10.dex */
public final class a implements j1 {

    /* renamed from: d */
    public long f306555d = System.currentTimeMillis();

    /* renamed from: e */
    public p f306556e;

    @Override // ft2.j1
    public void v6(LinkedList albumItems) {
        o.g(albumItems, "albumItems");
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f306555d;
        String str = c.f306563e;
        Iterator it = albumItems.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            i16 += ((GalleryItem$AlbumItem) it.next()).f130030f;
        }
        GalleryItem$AlbumItem galleryItem$AlbumItem = new GalleryItem$AlbumItem(str, i16);
        GalleryItem$AlbumItem galleryItem$AlbumItem2 = (GalleryItem$AlbumItem) n0.X(albumItems);
        galleryItem$AlbumItem.f130033i = galleryItem$AlbumItem2 != null ? galleryItem$AlbumItem2.f130033i : null;
        albumItems.add(0, galleryItem$AlbumItem);
        p pVar = this.f306556e;
        if (pVar != null) {
            pVar.invoke(albumItems, Long.valueOf(jCurrentTimeMillis));
        }
    }
}
