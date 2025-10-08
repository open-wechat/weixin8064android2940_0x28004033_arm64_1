package n1;

import java.util.Map;

/* loaded from: classes12.dex */
public abstract class a extends ph5.n {
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry element = (Map.Entry) obj;
        kotlin.jvm.internal.o.g(element, "element");
        Object key = element.getKey();
        f fVar = ((h) this).f308084d;
        Object obj2 = fVar.get(key);
        return obj2 != null ? kotlin.jvm.internal.o.b(obj2, element.getValue()) : element.getValue() == null && fVar.containsKey(element.getKey());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry element = (Map.Entry) obj;
        kotlin.jvm.internal.o.g(element, "element");
        return ((h) this).f308084d.remove(element.getKey(), element.getValue());
    }
}
