package n1;

import java.util.Map;

/* loaded from: classes6.dex */
public class b implements Map.Entry, ei5.a {

    /* renamed from: d, reason: collision with root package name */
    public final Object f308064d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f308065e;

    public b(Object obj, Object obj2) {
        this.f308064d = obj;
        this.f308065e = obj2;
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        Map.Entry entry = obj instanceof Map.Entry ? (Map.Entry) obj : null;
        return entry != null && kotlin.jvm.internal.o.b(entry.getKey(), this.f308064d) && kotlin.jvm.internal.o.b(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public Object getKey() {
        return this.f308064d;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return this.f308065e;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        Object obj = this.f308064d;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        Object value = getValue();
        return (value != null ? value.hashCode() : 0) ^ iHashCode;
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f308064d);
        sb6.append('=');
        sb6.append(getValue());
        return sb6.toString();
    }
}
