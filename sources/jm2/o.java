package jm2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import wq4.al2;
import wq4.jx0;

/* loaded from: classes2.dex */
public final class o {

    /* renamed from: e, reason: collision with root package name */
    public static final o f281160e = new o();

    /* renamed from: a, reason: collision with root package name */
    public final pj0.o f281161a = new pj0.o(new qj0.g(new qj0.b(100, Integer.MAX_VALUE), new qj0.h(1, 5), 1, "finder_action_fav_post_quene"));

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentLinkedQueue f281162b = new ConcurrentLinkedQueue();

    /* renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f281163c = new ConcurrentHashMap();

    /* renamed from: d, reason: collision with root package name */
    public final Runnable f281164d = new n(this);

    public static void a(o oVar, FinderItem feed, boolean z16, int i16, h1 h1Var, al2 contextObj, int i17, String str, jx0 jx0Var, int i18, Object obj) {
        h1 h1Var2 = (i18 & 8) != 0 ? null : h1Var;
        int i19 = (i18 & 32) != 0 ? 0 : i17;
        String str2 = (i18 & 64) != 0 ? null : str;
        jx0 newLifeReportInfo = (i18 & 128) != 0 ? new jx0() : jx0Var;
        oVar.getClass();
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        kotlin.jvm.internal.o.g(newLifeReportInfo, "newLifeReportInfo");
        m2.j("Finder.FavActionMgr", "dolike " + feed.getUserName() + ' ' + z16, null);
        long j16 = feed.field_id;
        l lVar = new l(feed, j16, feed.getObjectNonceId(), z16, i16, h1Var2, contextObj, i19, str2, newLifeReportInfo);
        oVar.f281163c.put(Long.valueOf(j16), lVar);
        oVar.f281161a.b(new q(lVar), new m(oVar, lVar));
    }

    public final int b(FinderObject f16) {
        FinderItem finderItemH;
        FinderObject feedObject;
        kotlin.jvm.internal.o.g(f16, "f");
        a20 a20Var = a20.f118939a;
        if (((Boolean) a20Var.I0().p()).booleanValue()) {
            return f16.getFavCount();
        }
        if (f16.getId() == 0) {
            return f16.getLikeCount();
        }
        if ((((Number) a20Var.K().p()).intValue() == 1) && (finderItemH = cl2.k.f24702a.h(f16.getId())) != null && (feedObject = finderItemH.getFeedObject()) != null) {
            f16 = feedObject;
        }
        boolean z16 = f16.getFavFlag() == 1;
        l lVar = (l) this.f281163c.get(Long.valueOf(f16.getId()));
        boolean z17 = lVar != null ? lVar.f281127g : z16;
        return (!z16 || z16 == z17) ? (z16 || z16 == z17) ? f16.getFavCount() : f16.getFavCount() + 1 : f16.getFavCount() - 1;
    }

    public final boolean c(FinderObject feed) {
        kotlin.jvm.internal.o.g(feed, "feed");
        if (((Boolean) a20.f118939a.I0().p()).booleanValue()) {
            return feed.getFavFlag() == 1;
        }
        if (feed.getId() == 0) {
            return feed.getFavFlag() == 1;
        }
        boolean z16 = feed.getFavFlag() == 1;
        l lVar = (l) this.f281163c.get(Long.valueOf(feed.getId()));
        if (lVar != null) {
            z16 = lVar.f281127g;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return z16;
    }

    public final void d(l action) {
        kotlin.jvm.internal.o.g(action, "action");
        ConcurrentHashMap concurrentHashMap = this.f281163c;
        long j16 = action.f281125e;
        l lVar = (l) concurrentHashMap.get(Long.valueOf(j16));
        if (lVar != null) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (action.f281177c >= lVar.f281177c) {
                concurrentHashMap.remove(Long.valueOf(j16));
            }
        }
    }

    public final void e() {
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f281162b;
        if (concurrentLinkedQueue.size() <= 0) {
            return;
        }
        r rVar = (r) concurrentLinkedQueue.poll();
        boolean zB = rVar.b();
        m2.j("Finder.FavActionMgr", "tryNext isValid:" + zB + " action:" + rVar + " size:" + concurrentLinkedQueue.size(), null);
        if (!zB) {
            e();
            return;
        }
        this.f281161a.b(new q(rVar), new m(this, rVar));
    }
}
