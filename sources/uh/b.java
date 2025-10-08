package uh;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public class b {

    /* renamed from: d, reason: collision with root package name */
    public static final b f372940d = new b();

    /* renamed from: a, reason: collision with root package name */
    public final Map f372941a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final Map f372942b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final Map f372943c = new HashMap();

    public final vh.e a(Map map, long j16, int i16) {
        vh.e eVar;
        synchronized (map) {
            Map map2 = (Map) map.get(Long.valueOf(j16));
            if (map2 == null) {
                map2 = new HashMap();
                map.put(Long.valueOf(j16), map2);
            }
            eVar = (vh.e) map2.get(Integer.valueOf(i16));
        }
        return eVar;
    }

    public final void b(Map map, int i16, long j16, vh.e eVar, vh.d dVar) {
        synchronized (map) {
            Map map2 = (Map) map.get(Long.valueOf(j16));
            if (map2 == null) {
                map2 = new HashMap();
                map.put(Long.valueOf(j16), map2);
            }
            map2.put(Integer.valueOf(i16), eVar);
        }
    }
}
