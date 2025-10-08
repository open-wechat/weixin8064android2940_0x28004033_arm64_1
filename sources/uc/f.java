package uc;

import bv4.m;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.vb;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public abstract class f {

    /* renamed from: a */
    public static final LinkedHashMap f372011a;

    /* renamed from: b */
    public static final Map f372012b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        f372011a = linkedHashMap;
        a aVar = new a();
        m2.j("Luggage.Luggage", "plugin:[%s] installed", "luggage-core");
        linkedHashMap.put("luggage-core", aVar);
        f372012b = new HashMap();
    }

    public static b a(Class cls) {
        b bVar;
        Map map;
        if (cls == null) {
            return null;
        }
        ((vb) n0.c(vb.class)).waitFor();
        LinkedHashMap linkedHashMap = f372011a;
        ListIterator listIterator = new ArrayList(linkedHashMap.values()).listIterator(linkedHashMap.size());
        while (listIterator.hasPrevious()) {
            if (((c) listIterator.previous()) != null && (map = a.f372009a) != null && ((ConcurrentHashMap) map).get(cls) != null) {
                return (b) ((ConcurrentHashMap) map).get(cls);
            }
        }
        if (m.class.isAssignableFrom(cls)) {
            try {
                bVar = (b) n0.c(cls);
            } catch (Exception unused) {
                bVar = null;
            }
            if (bVar != null) {
                return bVar;
            }
        }
        m2.s("Luggage.Luggage", "no customize found for [%s]", cls.getCanonicalName());
        return null;
    }

    public static d b(Class cls) {
        Map map = f372012b;
        if (((HashMap) map).get(cls) != null) {
            return (d) ((HashMap) map).get(cls);
        }
        d dVar = (d) Proxy.newProxyInstance(d.class.getClassLoader(), new Class[]{cls}, new e());
        ((HashMap) map).put(cls, dVar);
        return dVar;
    }

    public static d c(Class cls) {
        return d(cls, true);
    }

    public static d d(Class cls, boolean z16) {
        Map map;
        if (cls == null) {
            if (z16) {
                return b(cls);
            }
            return null;
        }
        LinkedHashMap linkedHashMap = f372011a;
        ListIterator listIterator = new ArrayList(linkedHashMap.values()).listIterator(linkedHashMap.size());
        while (listIterator.hasPrevious()) {
            if (((c) listIterator.previous()) != null && (map = a.f372010b) != null && ((ConcurrentHashMap) map).get(cls) != null) {
                return (d) ((ConcurrentHashMap) map).get(cls);
            }
        }
        m2.s("Luggage.Luggage", "no profiler found for [%s], genDummy[%b]", cls.getCanonicalName(), Boolean.valueOf(z16));
        if (z16) {
            return b(cls);
        }
        return null;
    }

    public static void e(Class cls, b bVar) {
        if (cls == null || bVar == null) {
            return;
        }
        ((a) ((c) f372011a.get("luggage-core"))).getClass();
        ((ConcurrentHashMap) a.f372009a).put(cls, bVar);
    }

    public static void f(Class cls, d dVar) {
        if (cls == null || dVar == null) {
            return;
        }
        ((a) ((c) f372011a.get("luggage-core"))).getClass();
        ((ConcurrentHashMap) a.f372010b).put(cls, dVar);
    }
}
