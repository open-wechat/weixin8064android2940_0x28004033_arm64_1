package ft2;

import com.tencent.map.geolocation.sapp.TencentLocationUtils;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ExecutorService;

/* loaded from: classes10.dex */
public final class w1 implements y10.m0 {

    /* renamed from: e */
    public m1 f233542e;

    /* renamed from: f */
    public int f233543f = 3;

    /* renamed from: g */
    public int f233544g = 1;

    /* renamed from: a */
    public final HashSet f233538a = new HashSet();

    /* renamed from: b */
    public final HashSet f233539b = new HashSet();

    /* renamed from: c */
    public final HashSet f233540c = new HashSet();

    /* renamed from: d */
    public final HashSet f233541d = new HashSet();

    public static void a(w1 w1Var, LinkedList linkedList, long j16, boolean z16) {
        int i16;
        k1[] k1VarArr;
        int i17;
        long j17 = j16;
        int size = w1Var.f233541d.size();
        k1[] k1VarArr2 = new k1[size];
        w1Var.f233541d.toArray(k1VarArr2);
        int i18 = 0;
        while (i18 < size) {
            qt2.j0 j0Var = (qt2.j0) k1VarArr2[i18];
            if (j17 != j0Var.f339876b.K1) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AlbumPreviewUI", "%s %s, not my query, ignore.", Long.valueOf(j16), Long.valueOf(j0Var.f339876b.K1));
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AlbumPreviewUI", "If you saw too mush this log, maybe user had too many photos. This can be optimized.", null);
            } else {
                if (linkedList != null && !linkedList.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        GalleryItem$MediaItem galleryItem$MediaItem = (GalleryItem$MediaItem) it.next();
                        AlbumPreviewUI albumPreviewUI = j0Var.f339876b;
                        double d16 = albumPreviewUI.f130128l1;
                        int i19 = i18;
                        double d17 = albumPreviewUI.f130134p1;
                        int i26 = size;
                        k1[] k1VarArr3 = k1VarArr2;
                        if (TencentLocationUtils.distanceBetween(d16, d17, galleryItem$MediaItem.f130053q, galleryItem$MediaItem.f130052p) <= j0Var.f339875a) {
                            galleryItem$MediaItem.f130054r = "album_business_bubble_media_by_coordinate";
                            arrayList.add(galleryItem$MediaItem);
                        }
                        size = i26;
                        i18 = i19;
                        k1VarArr2 = k1VarArr3;
                    }
                    i16 = size;
                    k1VarArr = k1VarArr2;
                    i17 = i18;
                    linkedList.removeAll(arrayList);
                    arrayList.size();
                    Iterator it5 = arrayList.iterator();
                    while (it5.hasNext()) {
                        ((GalleryItem$MediaItem) it5.next()).toString();
                    }
                    if (!linkedList.isEmpty() && !arrayList.isEmpty()) {
                        linkedList.addAll(0, arrayList);
                    }
                    i18 = i17 + 1;
                    j17 = j16;
                    size = i16;
                    k1VarArr2 = k1VarArr;
                }
                i18 = i17 + 1;
                j17 = j16;
                size = i16;
                k1VarArr2 = k1VarArr;
            }
            i16 = size;
            k1VarArr = k1VarArr2;
            i17 = i18;
            i18 = i17 + 1;
            j17 = j16;
            size = i16;
            k1VarArr2 = k1VarArr;
        }
        int size2 = w1Var.f233540c.size();
        l1[] l1VarArr = new l1[size2];
        w1Var.f233540c.toArray(l1VarArr);
        for (int i27 = 0; i27 < size2; i27++) {
            l1VarArr[i27].p5(linkedList, j16, z16);
        }
    }

    public void b(l1 l1Var) {
        this.f233540c.add(l1Var);
    }

    public final void c() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaQueryService", "initQueryType: %d", Integer.valueOf(this.f233544g));
        int i16 = this.f233544g;
        if (i16 == 1) {
            this.f233542e = new q1();
        } else if (i16 != 2) {
            this.f233542e = new e();
        } else {
            this.f233542e = new r2();
        }
    }

    public void d() throws Throwable {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaQueryService", "queryAlbums, %s.", this);
        if (this.f233542e == null) {
            com.tencent.mm.sdk.platformtools.m2.f("MicroMsg.MediaQueryService", "media query not init, init again", null);
            c();
        }
        x0 x0VarM = p0.m();
        t1 t1Var = new t1(this);
        ExecutorService executorService = x0VarM.f233552f;
        if (executorService != null) {
            ((rd5.f) executorService).execute(t1Var);
        }
    }

    public void e(String str, int i16, long j16) {
        if (this.f233542e == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MediaQueryService", "media query not init, init again", null);
            c();
        }
        Long lValueOf = Long.valueOf(j16);
        boolean z16 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaQueryService", "queryMediaInAlbums, albumName: %s ticket: %d, stack: %s.", str, lValueOf, c4.b(true));
        ((f) this.f233542e).f233400g = true;
        p0.m().d(new v1(this, str, i16, j16));
    }

    public void f(l1 l1Var) {
        this.f233540c.remove(l1Var);
    }

    public void g(int i16) {
        this.f233544g = i16;
        c();
    }
}
