package xg0;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public class c {

    /* renamed from: b, reason: collision with root package name */
    public static final c f423322b = new c();

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f423323a = new ConcurrentHashMap();

    public void a() {
        ConcurrentHashMap concurrentHashMap = this.f423323a;
        Iterator it = concurrentHashMap.values().iterator();
        while (it.hasNext()) {
            ((b) it.next()).f423321a.clear();
        }
        concurrentHashMap.clear();
    }

    public g b(yg0.a aVar, CharSequence charSequence) {
        b bVar;
        g gVar = null;
        if (aVar == null || (bVar = (b) this.f423323a.get(Integer.valueOf(aVar.hashCode()))) == null) {
            return null;
        }
        synchronized (bVar) {
            LinkedList linkedList = (LinkedList) bVar.f423321a.get(charSequence.toString());
            if (linkedList != null && linkedList.size() != 0) {
                gVar = (g) linkedList.removeFirst();
            }
        }
        return gVar;
    }

    public void c(yg0.a aVar, g gVar) {
        if (aVar == null) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = this.f423323a;
        b bVar = (b) concurrentHashMap.get(Integer.valueOf(aVar.hashCode()));
        if (bVar != null) {
            bVar.a(gVar);
            concurrentHashMap.put(Integer.valueOf(aVar.hashCode()), bVar);
        } else {
            b bVar2 = new b();
            bVar2.a(gVar);
            concurrentHashMap.put(Integer.valueOf(aVar.hashCode()), bVar2);
        }
    }
}
