package xa3;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class y {

    /* renamed from: a */
    public static final y f422004a = new y();

    /* renamed from: b */
    public static final HashMap f422005b = new HashMap();

    /* renamed from: c */
    public static final HashMap f422006c = new HashMap();

    /* renamed from: d */
    public static final HashMap f422007d = new HashMap();

    public final void a(long j16) {
        synchronized (this) {
            StringBuilder sb6 = new StringBuilder("evictTimeoutCache, timestamp:");
            sb6.append(j16);
            sb6.append(", finderFeedDetailCache.size:");
            HashMap map = f422005b;
            sb6.append(map.size());
            sb6.append(", mvRecommendListCache.size:");
            sb6.append(f422006c.size());
            m2.j("MicroMsg.Mv.MusicMvCgiRetCache", sb6.toString(), null);
            ArrayList arrayList = new ArrayList();
            synchronized (map) {
                for (Map.Entry entry : map.entrySet()) {
                    if (j16 - ((e) entry.getValue()).f421887b > 180000) {
                        arrayList.add(entry.getKey());
                    }
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                f422005b.remove((f) it.next());
            }
            ArrayList arrayList2 = new ArrayList();
            HashMap map2 = f422006c;
            synchronized (map2) {
                for (Map.Entry entry2 : map2.entrySet()) {
                    if (j16 - ((a0) entry2.getValue()).f421868b > 180000) {
                        arrayList2.add(entry2.getKey());
                    }
                }
            }
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                f422006c.remove((b0) it5.next());
            }
            m2.j("MicroMsg.Mv.MusicMvCgiRetCache", "finished evictTimeoutCache, finderFeedDetailCache.size:" + f422005b.size() + ", mvRecommendListCache.size:" + f422006c.size(), null);
        }
    }
}
