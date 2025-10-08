package rg2;

import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import wq4.i14;

/* loaded from: classes9.dex */
public final class b {

    /* renamed from: b */
    public static i14 f345653b;

    /* renamed from: a */
    public static final b f345652a = new b();

    /* renamed from: c */
    public static final HashMap f345654c = new HashMap();

    /* renamed from: d */
    public static long f345655d = 1200000;

    /* renamed from: e */
    public static int f345656e = ((Number) a20.f118939a.u0().p()).intValue();

    public final long a(String key) {
        kotlin.jvm.internal.o.g(key, "key");
        HashMap map = f345654c;
        Object aVar = map.get(key);
        if (aVar == null) {
            aVar = new a();
            map.put(key, aVar);
        }
        return ((a) aVar).f345634a;
    }

    public final i14 b() {
        if (f345653b == null) {
            String strV = rg0.j1.u().d().v(com.tencent.mm.storage.y2.USERINFO_FINDER_NEARBY_LAST_SQUARE_STATUS_STRING_SYNC, "");
            kotlin.jvm.internal.o.d(strV);
            if (strV.length() == 0) {
                return null;
            }
            try {
                i14 i14Var = new i14();
                i14Var.parseFrom(x8.h(strV));
                f345653b = i14Var;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("CacheUtils", e16, "get lastSquareStatus", new Object[0]);
            }
        }
        return f345653b;
    }

    public final boolean c(String key) {
        kotlin.jvm.internal.o.g(key, "key");
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap map = f345654c;
        Object aVar = map.get(key);
        if (aVar == null) {
            aVar = new a();
            map.put(key, aVar);
        }
        return jCurrentTimeMillis > ((a) aVar).f345637d + ((long) f345656e);
    }

    public final void d(String key, int i16) {
        kotlin.jvm.internal.o.g(key, "key");
        HashMap map = f345654c;
        Object aVar = map.get(key);
        if (aVar == null) {
            aVar = new a();
            map.put(key, aVar);
        }
        ((a) aVar).f345640g = i16;
    }
}
