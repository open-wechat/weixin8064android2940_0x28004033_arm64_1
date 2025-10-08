package gt2;

import android.os.SystemClock;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes10.dex */
public final class e {

    /* renamed from: b */
    public boolean f255754b;

    /* renamed from: j */
    public boolean f255762j;

    /* renamed from: a */
    public final String f255753a = "MicroMsg.MediaLoaderCore[" + hashCode() + ']';

    /* renamed from: c */
    public final Set f255755c = new HashSet();

    /* renamed from: d */
    public final Map f255756d = new LinkedHashMap();

    /* renamed from: e */
    public final Map f255757e = new HashMap();

    /* renamed from: f */
    public final Map f255758f = new LinkedHashMap();

    /* renamed from: g */
    public final h0 f255759g = new h0();

    /* renamed from: h */
    public final h0 f255760h = new h0();

    /* renamed from: i */
    public final Map f255761i = new LinkedHashMap();

    /* JADX WARN: Removed duplicated region for block: B:129:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(gt2.e r16, gt2.n r17, gt2.e0 r18, gt2.k r19, long r20) {
        /*
            Method dump skipped, instructions count: 572
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gt2.e.a(gt2.e, gt2.n, gt2.e0, gt2.k, long):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:468:0x02f0 A[Catch: all -> 0x041a, TRY_ENTER, TryCatch #12 {all -> 0x041a, blocks: (B:471:0x0310, B:476:0x0321, B:492:0x0356, B:499:0x03aa, B:501:0x03ae, B:506:0x03de, B:511:0x03f9, B:513:0x03fd, B:515:0x040e, B:518:0x0416, B:525:0x042d, B:468:0x02f0, B:464:0x02e5), top: B:667:0x0310 }] */
    /* JADX WARN: Removed duplicated region for block: B:562:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:589:0x0521 A[Catch: all -> 0x0570, TryCatch #5 {all -> 0x0570, blocks: (B:561:0x049e, B:565:0x04e3, B:568:0x04e9, B:571:0x04ef, B:589:0x0521, B:593:0x0564), top: B:653:0x049e }] */
    /* JADX WARN: Removed duplicated region for block: B:593:0x0564 A[Catch: all -> 0x0570, TRY_LEAVE, TryCatch #5 {all -> 0x0570, blocks: (B:561:0x049e, B:565:0x04e3, B:568:0x04e9, B:571:0x04ef, B:589:0x0521, B:593:0x0564), top: B:653:0x049e }] */
    /* JADX WARN: Removed duplicated region for block: B:653:0x049e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:681:0x05c8 A[EDGE_INSN: B:681:0x05c8->B:615:0x05c8 BREAK  A[LOOP:0: B:390:0x019f->B:683:0x019f], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void b(gt2.e r52, gt2.n r53, gt2.s r54) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 1671
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gt2.e.b(gt2.e, gt2.n, gt2.s):void");
    }

    public final void c(n nVar, List list, List list2) {
        m2.j(this.f255753a, "checkMediaListExist:mediaList size=" + list.size() + ", deletedSet size=" + list2.size(), null);
        System.currentTimeMillis();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            GalleryItem$MediaItem galleryItem$MediaItem = (GalleryItem$MediaItem) it.next();
            if (nVar.f255809e) {
                return;
            }
            if (!f0.f255782a.a(galleryItem$MediaItem)) {
                list2.add(galleryItem$MediaItem);
                long j16 = galleryItem$MediaItem.f130047h;
                ((HashSet) this.f255755c).add(Long.valueOf(j16));
                this.f255756d.remove(Long.valueOf(j16));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(java.util.List r16, java.util.List r17, gt2.e0 r18) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gt2.e.d(java.util.List, java.util.List, gt2.e0):void");
    }

    public final void e(String str, long j16) {
        m2.j(this.f255753a, str + " cost=" + (SystemClock.uptimeMillis() - j16) + "ms", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:171:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0285 A[LOOP:3: B:269:0x027f->B:271:0x0285, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:274:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0080 A[EDGE_INSN: B:298:0x0080->B:175:0x0080 BREAK  A[LOOP:0: B:161:0x005a->B:301:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:301:? A[LOOP:0: B:161:0x005a->B:301:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List f(gt2.e0 r38, gt2.k r39, java.util.List r40, gt2.n r41) {
        /*
            Method dump skipped, instructions count: 905
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gt2.e.f(gt2.e0, gt2.k, java.util.List, gt2.n):java.util.List");
    }
}
