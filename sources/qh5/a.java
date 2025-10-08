package qh5;

import java.util.Map;

/* loaded from: classes14.dex */
public abstract class a extends ph5.n {
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry element = (Map.Entry) obj;
        kotlin.jvm.internal.o.g(element, "element");
        return ((n) this).f337178d.f(element);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry element = (Map.Entry) obj;
        kotlin.jvm.internal.o.g(element, "element");
        m mVar = ((n) this).f337178d;
        mVar.getClass();
        mVar.c();
        int iH = mVar.h(element.getKey());
        if (iH < 0) {
            return false;
        }
        Object[] objArr = mVar.f337166e;
        kotlin.jvm.internal.o.d(objArr);
        if (!kotlin.jvm.internal.o.b(objArr[iH], element.getValue())) {
            return false;
        }
        mVar.k(iH);
        return true;
    }
}
