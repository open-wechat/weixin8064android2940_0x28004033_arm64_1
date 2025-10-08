package qh5;

import java.util.Map;

/* loaded from: classes12.dex */
public final class i implements Map.Entry, ei5.e {

    /* renamed from: d, reason: collision with root package name */
    public final m f337158d;

    /* renamed from: e, reason: collision with root package name */
    public final int f337159e;

    public i(m map, int i16) {
        kotlin.jvm.internal.o.g(map, "map");
        this.f337158d = map;
        this.f337159e = i16;
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            if (kotlin.jvm.internal.o.b(entry.getKey(), getKey()) && kotlin.jvm.internal.o.b(entry.getValue(), getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public Object getKey() {
        return this.f337158d.f337165d[this.f337159e];
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        Object[] objArr = this.f337158d.f337166e;
        kotlin.jvm.internal.o.d(objArr);
        return objArr[this.f337159e];
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        Object key = getKey();
        int iHashCode = key != null ? key.hashCode() : 0;
        Object value = getValue();
        return iHashCode ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        m mVar = this.f337158d;
        mVar.c();
        Object[] objArrC = mVar.f337166e;
        if (objArrC == null) {
            objArrC = f.c(mVar.f337165d.length);
            mVar.f337166e = objArrC;
        }
        int i16 = this.f337159e;
        Object obj2 = objArrC[i16];
        objArrC[i16] = obj;
        return obj2;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(getKey());
        sb6.append('=');
        sb6.append(getValue());
        return sb6.toString();
    }
}
