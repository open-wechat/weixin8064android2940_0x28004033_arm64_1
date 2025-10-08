package qt2;

import com.tencent.mm.plugin.gallery.model.GalleryItem$LivePhotoMediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import vj.m9;
import vj.u7;
import vj.v7;

/* loaded from: classes10.dex */
public class s1 {

    /* renamed from: a */
    public final /* synthetic */ t1 f340010a;

    public s1(t1 t1Var) {
        this.f340010a = t1Var;
    }

    public void a(List list, boolean z16) {
        boolean z17;
        a aVar;
        t1 t1Var = this.f340010a;
        WeakReference weakReference = t1Var.f340036e;
        if (weakReference != null && (aVar = (a) weakReference.get()) != null) {
            if (z16 || aVar.C() > list.size()) {
                t1.a(t1Var, list);
            } else {
                t1.a(t1Var, list.subList(aVar.C(), list.size()));
            }
        }
        LinkedList linkedList = new LinkedList();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ft2.k2 k2Var = (ft2.k2) it.next();
            if (k2Var.f233450c.contains("image")) {
                GalleryItem$MediaItem galleryItem$MediaItemB = GalleryItem$MediaItem.b(1, k2Var.f233448a, k2Var.f233449b, "", k2Var.f233450c);
                galleryItem$MediaItemB.f130048i = k2Var.f233451d;
                linkedList.add(galleryItem$MediaItemB);
                arrayList.add(Long.valueOf(k2Var.f233448a));
            } else if (k2Var.f233450c.contains("video")) {
                GalleryItem$MediaItem galleryItem$MediaItemB2 = GalleryItem$MediaItem.b(2, k2Var.f233448a, k2Var.f233449b, "", k2Var.f233450c);
                galleryItem$MediaItemB2.f130048i = k2Var.f233451d;
                linkedList.add(galleryItem$MediaItemB2);
            }
        }
        r1 r1Var = t1Var.f340039h;
        if (r1Var != null && r1Var.f339996a && !arrayList.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j("QuerySmartGalleryAlbumMediaTask", "switch to smart folder to query live photo size: %d", Integer.valueOf(arrayList.size()));
            HashMap mapFa = ((br.q) ((u7) bv4.n0.c(u7.class))).fa(arrayList);
            ArrayList arrayList2 = new ArrayList();
            WeakReference weakReference2 = t1Var.f340036e;
            if (weakReference2 != null) {
                arrayList2 = ((a) weakReference2.get()).f339701g;
            }
            for (int i16 = 0; i16 < linkedList.size(); i16++) {
                GalleryItem$MediaItem galleryItem$MediaItem = (GalleryItem$MediaItem) linkedList.get(i16);
                if (galleryItem$MediaItem.getType() == 1 && mapFa.containsKey(Long.valueOf(galleryItem$MediaItem.f130047h)) && Boolean.TRUE.equals(mapFa.get(Long.valueOf(galleryItem$MediaItem.f130047h)))) {
                    com.tencent.mm.sdk.platformtools.m2.j("QuerySmartGalleryAlbumMediaTask", "QuerySmartGalleryAlbumMediaTask %d is LivePhoto currentListSize: %d", Long.valueOf(galleryItem$MediaItem.f130047h), Integer.valueOf(arrayList2.size()));
                    Iterator it5 = arrayList2.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            z17 = false;
                            break;
                        }
                        GalleryItem$MediaItem galleryItem$MediaItem2 = (GalleryItem$MediaItem) it5.next();
                        long j16 = galleryItem$MediaItem2.f130047h;
                        if (j16 == galleryItem$MediaItem.f130047h) {
                            com.tencent.mm.sdk.platformtools.m2.j("QuerySmartGalleryAlbumMediaTask", "QuerySmartGalleryAlbumMediaTask switch folder, livePhoto is exist >> %d", Long.valueOf(j16));
                            linkedList.remove(i16);
                            linkedList.add(i16, galleryItem$MediaItem2);
                            z17 = true;
                            break;
                        }
                    }
                    if (!z17) {
                        linkedList.remove(i16);
                        GalleryItem$MediaItem galleryItem$MediaItemA = GalleryItem$MediaItem.a(6, galleryItem$MediaItem.f130047h);
                        galleryItem$MediaItemA.f130048i = galleryItem$MediaItem.f130048i;
                        v7 v7Var = (v7) bv4.n0.c(v7.class);
                        galleryItem$MediaItemA.f130043d = ((br.s) v7Var).aa(m9.f383184d, galleryItem$MediaItem.f130047h + "");
                        galleryItem$MediaItemA.f130046g = galleryItem$MediaItem.f130043d;
                        galleryItem$MediaItemA.f130051o = galleryItem$MediaItem.f130051o;
                        if (galleryItem$MediaItemA instanceof GalleryItem$LivePhotoMediaItem) {
                            GalleryItem$LivePhotoMediaItem galleryItem$LivePhotoMediaItem = (GalleryItem$LivePhotoMediaItem) galleryItem$MediaItemA;
                            r1 r1Var2 = t1Var.f340039h;
                            galleryItem$LivePhotoMediaItem.E = (r1Var2 == null || !r1Var2.f339997b) ? 0 : 1;
                        }
                        linkedList.add(i16, galleryItem$MediaItemA);
                    }
                }
            }
        }
        q1 q1Var = new q1(null);
        q1Var.f339971d = t1Var.f340036e;
        q1Var.f339972e = t1Var.f340037f;
        q1Var.f339975h = linkedList;
        q1Var.f339974g = t1Var.f340038g;
        q1Var.f339978n = z16;
        ft2.p0.m().c(q1Var);
        com.tencent.mm.sdk.platformtools.m2.j("QuerySmartGalleryAlbumMediaTask", "finish page query.", null);
    }
}
