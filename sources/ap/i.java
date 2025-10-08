package ap;

import com.tencent.mm.plugin.finder.assist.j9;
import com.tencent.mm.plugin.finder.playlist.d2;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import dz0.pa;
import java.util.Iterator;
import java.util.List;

@cv4.b
/* loaded from: classes2.dex */
public final class i extends bv4.w {

    /* renamed from: i */
    public static final boolean f8369i;

    /* renamed from: d */
    public final com.tencent.mm.sdk.platformtools.c0 f8370d = new com.tencent.mm.sdk.platformtools.c0(200);

    /* renamed from: e */
    public final com.tencent.mm.sdk.platformtools.c0 f8371e = new com.tencent.mm.sdk.platformtools.c0(200);

    /* renamed from: f */
    public final bp.a f8372f = new bp.a();

    /* renamed from: g */
    public final d2 f8373g = new d2();

    /* renamed from: h */
    public Integer f8374h;

    static {
        a20 a20Var = a20.f118939a;
        f8369i = ((Boolean) ((o32.g) ((oh5.n) a20.Sc).getValue()).p()).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.tencent.mm.plugin.finder.storage.FinderItem aa(ap.i r0, java.lang.String r1, int r2, int r3, java.lang.Object r4) {
        /*
            r3 = r3 & 2
            r4 = 0
            if (r3 == 0) goto L6
            r2 = r4
        L6:
            if (r1 == 0) goto L11
            r0.getClass()
            int r3 = r1.length()
            if (r3 != 0) goto L12
        L11:
            r4 = 1
        L12:
            if (r4 == 0) goto L15
            goto L24
        L15:
            com.tencent.mm.sdk.platformtools.c0 r3 = r0.f8371e
            java.lang.Object r1 = r3.b(r1)
            java.lang.Long r1 = (java.lang.Long) r1
            if (r1 == 0) goto L24
            long r3 = r1.longValue()
            goto L26
        L24:
            r3 = 0
        L26:
            com.tencent.mm.plugin.finder.storage.FinderItem r0 = r0.da(r3, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ap.i.aa(ap.i, java.lang.String, int, int, java.lang.Object):com.tencent.mm.plugin.finder.storage.FinderItem");
    }

    public final FinderItem da(long j16, int i16) {
        e eVar;
        FinderItem finderItemH = cl2.k.f24702a.h(j16);
        if (finderItemH != null && i16 != 0 && f8369i) {
            String str = i16 + '_' + ah0.v.t(finderItemH.getId());
            com.tencent.mm.sdk.platformtools.c0 c0Var = (com.tencent.mm.sdk.platformtools.c0) this.f8370d.b(Integer.valueOf(i16));
            if (c0Var != null && (eVar = (e) c0Var.b(str)) != null) {
                finderItemH.getFeedObject().setRecommendReason(eVar.f8353c);
            }
        }
        return finderItemH;
    }

    public final a20 fa() {
        return a20.f118939a;
    }

    public final String ga(int i16) {
        String str = i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? i16 != 7 ? i16 != 8 ? i16 != 10 ? "" : "network" : "cleaner" : EnvConsts.ACTIVITY_MANAGER_SRVNAME : "preload" : "fans" : "feed" : "follow";
        if (str.length() == 0) {
            j9 j9Var = j9.f96800a;
            return j9.f96802c + "page/";
        }
        StringBuilder sb6 = new StringBuilder();
        j9 j9Var2 = j9.f96800a;
        sb6.append(j9.f96802c + "page/");
        sb6.append(str);
        sb6.append('/');
        return sb6.toString();
    }

    public final void ma(FinderItem feed, int i16, int i17, long j16) {
        kotlin.jvm.internal.o.g(feed, "feed");
        cl2.k.f24702a.n(feed, new cl2.i(i17, j16));
        sa(feed.getFeedObject(), i16);
        ((dz0.d2) ((pa) bv4.n0.c(pa.class))).ic(feed.getFeedObject(), i16);
    }

    public final void sa(FinderObject feed, int i16) {
        kotlin.jvm.internal.o.g(feed, "feed");
        if (f8369i) {
            ((e) ((com.tencent.mm.sdk.platformtools.c0) this.f8370d.c(Integer.valueOf(i16), h.f8366d)).c(i16 + '_' + ah0.v.t(feed.getId()), new g(feed, i16))).f8353c = feed.getRecommendReason();
        }
    }

    public final void ya(List feeds, int i16, int i17, long j16) {
        kotlin.jvm.internal.o.g(feeds, "feeds");
        Iterator it = feeds.iterator();
        while (it.hasNext()) {
            ma((FinderItem) it.next(), i16, i17, j16);
        }
    }
}
