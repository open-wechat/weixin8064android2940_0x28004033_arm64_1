package qt2;

import android.net.Uri;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.zk0;

/* loaded from: classes10.dex */
public class v1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public WeakReference f340057d;

    /* renamed from: e, reason: collision with root package name */
    public WeakReference f340058e;

    /* renamed from: f, reason: collision with root package name */
    public WeakReference f340059f;

    /* renamed from: g, reason: collision with root package name */
    public List f340060g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f340061h;

    /* renamed from: i, reason: collision with root package name */
    public int f340062i;

    public v1(p0 p0Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator it;
        ft2.n2 n2Var;
        List list;
        int i16;
        int i17;
        Uri uri = ft2.n2.f233458e;
        ft2.n2 n2Var2 = ft2.m2.f233455a;
        u1 u1Var = new u1(this);
        List list2 = this.f340060g;
        int i18 = this.f340062i;
        n2Var2.f233461c = false;
        LinkedList linkedList = new LinkedList();
        boolean zL0 = x8.L0(list2);
        Object[] objArr = null;
        List list3 = list2;
        if (zL0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SmartGalleryQueryUtil", "query fav media id list now.", null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SmartGalleryQueryUtil", "query fav media id, type: %d.", Integer.valueOf(i18));
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (i18 == 1) {
                arrayList2.add(2);
            } else if (i18 == 2) {
                arrayList2.add(4);
            } else if (i18 != 3) {
                arrayList2.add(2);
            } else {
                arrayList2.add(21);
            }
            ((yz.s) ((zz.z) bv4.n0.c(zz.z.class))).getClass();
            List listV3 = ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).cb().V3(null, null, arrayList2);
            if (!x8.L0(listV3)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SmartGalleryQueryUtil", "fav list contains img or video.", null);
                arrayList.addAll(listV3);
            }
            boolean zL02 = x8.L0(arrayList);
            list3 = arrayList;
            if (zL02) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SmartGalleryQueryUtil", "fav list do not contain img or video.", null);
                u1Var.p5(linkedList, -1L, true);
                return;
            }
        }
        int size = list3.size();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SmartGalleryQueryUtil", "fav count: %d.", Integer.valueOf(size));
        int iMin = Math.min(size, 100);
        int i19 = iMin + 0;
        boolean z16 = true;
        int i26 = 0;
        List list4 = list3;
        while (!n2Var2.f233461c) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SmartGalleryQueryUtil", "get fav, count: %d.", Integer.valueOf(iMin));
            List listSubList = list4.subList(i26, i19);
            ArrayList arrayList3 = new ArrayList();
            if (x8.L0(listSubList)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SmartGalleryQueryUtil", "getFavMediaItemByIds, ids is invalid.", objArr);
            } else {
                ArrayList arrayList4 = new ArrayList();
                int i27 = 0;
                while (true) {
                    int iMin2 = Math.min(i27 + 20, listSubList.size());
                    zz.w wVar = (zz.w) bv4.n0.c(zz.w.class);
                    List listSubList2 = listSubList.subList(i27, iMin2);
                    ((yz.u) wVar).getClass();
                    ArrayList arrayListZ7 = ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().Z7(listSubList2, null, null, null, false);
                    if (arrayListZ7 != null && arrayListZ7.size() > 0) {
                        arrayList4.addAll(arrayListZ7);
                    }
                    if (iMin2 >= listSubList.size()) {
                        break;
                    } else {
                        i27 = iMin2;
                    }
                }
                Iterator it5 = arrayList4.iterator();
                while (it5.hasNext()) {
                    gl.j3 j3Var = (gl.j3) it5.next();
                    if (j3Var.field_favProto.f410838f.size() != 0) {
                        int size2 = j3Var.field_favProto.f410838f.size() - 1;
                        list4 = list4;
                        while (size2 >= 0) {
                            zk0 zk0Var = (zk0) j3Var.field_favProto.f410838f.get(size2);
                            ((yz.q) ((zz.u) bv4.n0.c(zz.u.class))).getClass();
                            if (w6.k(vz1.o1.x(zk0Var))) {
                                it = it5;
                                if (i18 == 1) {
                                    n2Var = n2Var2;
                                    list = list4;
                                    i16 = i18;
                                    if (zk0Var.I == 2) {
                                        ((yz.q) ((zz.u) bv4.n0.c(zz.u.class))).getClass();
                                        GalleryItem$MediaItem galleryItem$MediaItemB = GalleryItem$MediaItem.b(1, -1L, vz1.o1.x(zk0Var), "", "image/fav");
                                        galleryItem$MediaItemB.f130048i = j3Var.field_updateTime;
                                        arrayList3.add(galleryItem$MediaItemB);
                                    }
                                } else if (i18 != 2) {
                                    if (i18 == 3) {
                                        int i28 = zk0Var.I;
                                        n2Var = n2Var2;
                                        if (i28 != 2) {
                                            i17 = (i28 == 4 || i28 == 15) ? 2 : 2;
                                        }
                                        if (i28 == i17) {
                                            ((yz.q) ((zz.u) bv4.n0.c(zz.u.class))).getClass();
                                            GalleryItem$MediaItem galleryItem$MediaItemB2 = GalleryItem$MediaItem.b(1, -1L, vz1.o1.x(zk0Var), "", "image/fav");
                                            list = list4;
                                            i16 = i18;
                                            galleryItem$MediaItemB2.f130048i = j3Var.field_updateTime;
                                            arrayList3.add(galleryItem$MediaItemB2);
                                        } else {
                                            list = list4;
                                            i16 = i18;
                                            ((yz.q) ((zz.u) bv4.n0.c(zz.u.class))).getClass();
                                            GalleryItem$MediaItem galleryItem$MediaItemB3 = GalleryItem$MediaItem.b(2, -1L, vz1.o1.x(zk0Var), "", "video/fav");
                                            galleryItem$MediaItemB3.f130048i = j3Var.field_updateTime;
                                            arrayList3.add(galleryItem$MediaItemB3);
                                        }
                                    }
                                    list = list4;
                                    i16 = i18;
                                } else {
                                    n2Var = n2Var2;
                                    list = list4;
                                    i16 = i18;
                                    int i29 = zk0Var.I;
                                    if (i29 == 4 || i29 == 15) {
                                        ((yz.q) ((zz.u) bv4.n0.c(zz.u.class))).getClass();
                                        GalleryItem$MediaItem galleryItem$MediaItemB4 = GalleryItem$MediaItem.b(2, -1L, vz1.o1.x(zk0Var), "", "video/fav");
                                        galleryItem$MediaItemB4.f130048i = j3Var.field_updateTime;
                                        arrayList3.add(galleryItem$MediaItemB4);
                                    }
                                }
                                size2--;
                                i18 = i16;
                                it5 = it;
                                n2Var2 = n2Var;
                                list4 = list;
                            } else {
                                it = it5;
                            }
                            n2Var = n2Var2;
                            list = list4;
                            i16 = i18;
                            size2--;
                            i18 = i16;
                            it5 = it;
                            n2Var2 = n2Var;
                            list4 = list;
                        }
                    }
                }
            }
            ft2.n2 n2Var3 = n2Var2;
            List list5 = list4;
            int i36 = i18;
            linkedList.addAll(arrayList3);
            boolean z17 = z16;
            u1Var.p5(linkedList, -1L, z17);
            z16 = z17 ? false : z17;
            int size3 = size - linkedList.size();
            if (size3 > 0) {
                int iMin3 = Math.min(size3, 100);
                iMin = iMin3;
                int i37 = i19;
                i19 += iMin3;
                i26 = i37;
            }
            if (i19 >= size) {
                return;
            }
            i18 = i36;
            n2Var2 = n2Var3;
            list4 = list5;
            objArr = null;
        }
    }
}
