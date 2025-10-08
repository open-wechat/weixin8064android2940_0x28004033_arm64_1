package dg1;

import com.tencent.mm.pluginsdk.model.app.t0;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public class b extends zf1.a {

    /* renamed from: b */
    public static b f211096b;

    /* renamed from: c */
    public static boolean f211097c;

    /* renamed from: d */
    public static final ConcurrentHashMap f211098d;

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        f211098d = concurrentHashMap;
        concurrentHashMap.put(3, new eg1.e());
        concurrentHashMap.put(47, new eg1.d());
        concurrentHashMap.put(49, new eg1.c());
        concurrentHashMap.put(34, new eg1.h());
        eg1.g gVar = new eg1.g();
        concurrentHashMap.put(43, gVar);
        concurrentHashMap.put(44, gVar);
        concurrentHashMap.put(62, gVar);
        eg1.f fVar = new eg1.f();
        concurrentHashMap.put(48, fVar);
        concurrentHashMap.put(42, fVar);
        concurrentHashMap.put(66, fVar);
        concurrentHashMap.put(10000, fVar);
        concurrentHashMap.put(1, fVar);
        concurrentHashMap.put(37, fVar);
        concurrentHashMap.put(40, fVar);
        concurrentHashMap.put(50, fVar);
        concurrentHashMap.put(838860849, fVar);
    }

    public static b d() {
        if (f211096b == null) {
            b bVar = new b();
            f211096b = bVar;
            zf1.a.a(bVar);
        }
        return f211096b;
    }

    public static boolean e(int i16) {
        return i16 == 3 || i16 == 43 || i16 == 44 || i16 == 62 || i16 == 34 || t0.c(i16) == 49;
    }

    @Override // zf1.a
    public void b() {
        f211096b = null;
    }

    public i c(int i16) {
        return (i) f211098d.get(Integer.valueOf(i16));
    }
}
