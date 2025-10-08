package br1;

import cr1.c;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes14.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f17496a = new WeakHashMap();

    /* renamed from: b, reason: collision with root package name */
    public static final Map f17497b = new WeakHashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final Map f17498c = new WeakHashMap();

    public static cr1.b a(Object obj, boolean z16) {
        if (obj == null) {
            return null;
        }
        Map map = f17496a;
        cr1.b bVar = (cr1.b) ((WeakHashMap) map).get(obj);
        if (bVar != null || !z16) {
            return bVar;
        }
        cr1.b bVar2 = new cr1.b();
        ((WeakHashMap) map).put(obj, bVar2);
        return bVar2;
    }

    public static c b(Object obj, boolean z16) {
        if (obj == null) {
            return null;
        }
        Map map = f17497b;
        c cVar = (c) ((WeakHashMap) map).get(obj);
        if (cVar != null || !z16) {
            return cVar;
        }
        c cVar2 = new c();
        ((WeakHashMap) map).put(obj, cVar2);
        return cVar2;
    }
}
