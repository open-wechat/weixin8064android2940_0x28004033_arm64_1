package ul;

import com.tencent.mm.cache.ArtistCacheManager;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes13.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f373946a = new HashMap();

    public c(ArtistCacheManager artistCacheManager) {
    }

    public void a() {
        m2.j("MicroMsg.ArtistCacheManager", "clearAll: ", null);
        Iterator it = this.f373946a.entrySet().iterator();
        while (it.hasNext()) {
            ((m) ((Map.Entry) it.next()).getValue()).onDestroy();
        }
    }

    public m b(gk.a aVar) {
        HashMap map = this.f373946a;
        if (!map.containsKey(aVar)) {
            int iOrdinal = aVar.ordinal();
            m tVar = iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? iOrdinal != 6 ? iOrdinal != 7 ? null : new t() : new l() : new d() : new g() : new s() : new e();
            if (tVar != null) {
                tVar.onCreate();
            }
            if (tVar != null && !map.containsKey(aVar)) {
                map.put(aVar, tVar);
            }
        }
        return (m) map.get(aVar);
    }
}
