package ft2;

import com.tencent.mm.plugin.gallery.model.GalleryItem$AlbumItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public final class b implements gt2.o {

    /* renamed from: a */
    public final /* synthetic */ d f233366a;

    public b(d dVar) {
        this.f233366a = dVar;
    }

    @Override // gt2.o
    public void a() {
    }

    @Override // gt2.o
    public void b(List result, boolean z16) {
        String str;
        String str2;
        GalleryItem$AlbumItem galleryItem$AlbumItem;
        kotlin.jvm.internal.o.g(result, "result");
        d dVar = this.f233366a;
        dVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AlbumMediaQueryServiceImpl", "[MediaLoader.LoaderListener] onDataLoad %s", Integer.valueOf(result.size()));
        List list = dVar.f233377e;
        ((ArrayList) list).clear();
        ((ArrayList) list).addAll(result);
        LinkedList linkedList = new LinkedList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            ht2.b bVar = (ht2.b) it.next();
            String str3 = bVar.f264803a;
            List list2 = bVar.f264804b;
            Integer numValueOf = Integer.valueOf(list2.size());
            boolean z17 = bVar instanceof ht2.c;
            Boolean boolValueOf = Boolean.valueOf(z17);
            String str4 = bVar.f264805c;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AlbumMediaQueryServiceImpl", "name:%s bucketId:%s mediasize:%d isprivate:%b", str3, str4, numValueOf, boolValueOf);
            if (!list2.isEmpty() || !z17) {
                if (z17) {
                    galleryItem$AlbumItem = ((ht2.c) bVar).f264809g;
                } else {
                    GalleryItem$AlbumItem galleryItem$AlbumItem2 = new GalleryItem$AlbumItem(bVar.f264803a, list2.size());
                    galleryItem$AlbumItem2.o(str4);
                    galleryItem$AlbumItem2.f130033i = (GalleryItem$MediaItem) ph5.n0.Y(list2, 0);
                    galleryItem$AlbumItem2.f130034m = bVar.f264806d;
                    galleryItem$AlbumItem2.f130035n = bVar.f264807e == 2;
                    galleryItem$AlbumItem = galleryItem$AlbumItem2;
                }
                linkedList.add(galleryItem$AlbumItem);
            }
        }
        if (!z16) {
            ht2.b bVar2 = dVar.f233378f;
            String str5 = "";
            if (bVar2 == null || (str = bVar2.f264803a) == null) {
                str = "";
            }
            if (bVar2 != null && (str2 = bVar2.f264805c) != null) {
                str5 = str2;
            }
            dVar.f233378f = dVar.a(list, str, str5);
        }
        y10.g0 g0Var = dVar.f233373a;
        if (g0Var != null) {
            g0Var.a(linkedList, Boolean.valueOf(z16));
        }
    }

    @Override // gt2.o
    public void c() {
    }
}
