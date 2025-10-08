package h71;

import android.text.TextUtils;
import android.webkit.URLUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Set;

/* loaded from: classes8.dex */
public class l {

    /* renamed from: c, reason: collision with root package name */
    public static volatile l f259575c;

    /* renamed from: b, reason: collision with root package name */
    public final Set f259577b = Collections.synchronizedSet(new HashSet());

    /* renamed from: a, reason: collision with root package name */
    public final r f259576a = new r();

    public static l b() {
        if (f259575c != null) {
            return f259575c;
        }
        throw new IllegalStateException("Video SDK has not been initialized! Call init() first!");
    }

    public long a(String str) {
        f71.i iVar;
        r rVar = this.f259576a;
        rVar.getClass();
        long j16 = 0;
        if (!TextUtils.isEmpty(str) && rVar.f259595c != null) {
            String strU = j71.g.u(str);
            f71.m mVar = (f71.m) rVar.f259595c;
            synchronized (mVar) {
                NavigableSet<f71.i> navigableSetC = mVar.c(strU);
                if (navigableSetC != null && (((iVar = (f71.i) navigableSetC.first()) == null || !iVar.f226203i || iVar.f226201g < 0 || iVar.f226199e == 0) && iVar != null && iVar.f226201g >= 0)) {
                    for (f71.i iVar2 : navigableSetC) {
                        if (!iVar2.f226203i) {
                            break;
                        }
                        j16 += iVar2.f226200f;
                    }
                }
            }
        }
        return j16;
    }

    public boolean c(String str) {
        f71.i iVar;
        r rVar = this.f259576a;
        rVar.getClass();
        if (TextUtils.isEmpty(str) || rVar.f259595c == null) {
            return false;
        }
        String strU = j71.g.u(str);
        f71.m mVar = (f71.m) rVar.f259595c;
        synchronized (mVar) {
            NavigableSet<f71.i> navigableSetC = mVar.c(strU);
            if (navigableSetC != null && (iVar = (f71.i) navigableSetC.first()) != null) {
                long j16 = iVar.f226201g;
                long j17 = 0;
                if (j16 >= 0) {
                    for (f71.i iVar2 : navigableSetC) {
                        if (!iVar2.f226203i) {
                            return false;
                        }
                        j17 += iVar2.f226200f;
                    }
                    if (j17 >= j16) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public boolean d(String str, long j16) {
        if (TextUtils.isEmpty(str) || !URLUtil.isNetworkUrl(str)) {
            j71.g.p(4, "VideoManager", "preload, not valid url, url=" + str, null);
            return false;
        }
        if (!e71.a.a().f219494c) {
            j71.g.p(4, "VideoManager", "preload, video proxy & cache disabled", null);
            return false;
        }
        if (this.f259577b.contains(str)) {
            j71.g.p(4, "VideoManager", "preload, same url in preloading, url=" + str, null);
            return false;
        }
        if (j71.g.m(str)) {
            j71.g.p(4, "VideoManager", "preload, m3u8 is not supported, url=" + str, null);
            return false;
        }
        if (c(str)) {
            j71.g.p(4, "VideoManager", "preload, video already cached, url=" + str, null);
        } else {
            boolean z16 = j16 == -1 || a(str) < j16;
            if (!z16) {
                j71.g.p(4, "VideoManager", "preload, no need to preload, preloadSync skipped, url=" + str, null);
                return false;
            }
            try {
                j71.p.b(new j(this, str, j16, 0L, 0, z16, false, null), "preloadAsync");
            } catch (Exception e16) {
                j71.g.p(6, "VideoManager", "preload, preloadSync error, url=" + str + " msg=" + e16.getMessage(), null);
            }
        }
        return true;
    }

    public void e(ArrayList arrayList, String str) {
        if (TextUtils.isEmpty(str)) {
            str = "preloadMediasAsync";
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            g gVar = (g) it.next();
            if (!c(gVar.f259562a)) {
                arrayList2.add(new k(this, gVar, -1L, null, str));
            } else {
                j71.g.p(4, str, "preloadMediasAsync, url " + gVar.f259562a + " already cached, cacheMaxBytes=-1", null);
            }
        }
        if (arrayList2.size() > 0) {
            synchronized (j71.p.class) {
                j71.o oVar = new j71.o(2);
                Long l16 = 1L;
                Iterator it5 = arrayList2.iterator();
                while (it5.hasNext()) {
                    Runnable runnable = (Runnable) it5.next();
                    Long lValueOf = Long.valueOf(l16.longValue() + 1);
                    oVar.execute(new j71.m(runnable, null, l16.longValue()));
                    l16 = lValueOf;
                }
                oVar.shutdown();
            }
        }
    }
}
