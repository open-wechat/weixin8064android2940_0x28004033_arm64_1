package n1;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes12.dex */
public final class n extends ph5.o implements l1.c {

    /* renamed from: d, reason: collision with root package name */
    public final d f308088d;

    public n(d map) {
        kotlin.jvm.internal.o.g(map, "map");
        this.f308088d = map;
    }

    @Override // ph5.b, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry element = (Map.Entry) obj;
        kotlin.jvm.internal.o.g(element, "element");
        Object key = element.getKey();
        d dVar = this.f308088d;
        Object obj2 = dVar.get(key);
        return obj2 != null ? kotlin.jvm.internal.o.b(obj2, element.getValue()) : element.getValue() == null && dVar.containsKey(element.getKey());
    }

    @Override // ph5.b
    public int d() {
        d dVar = this.f308088d;
        dVar.getClass();
        return dVar.f308070e;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new o(this.f308088d.f308069d);
    }
}
