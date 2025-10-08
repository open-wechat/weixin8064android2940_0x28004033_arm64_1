package uj5;

import java.util.Map;

/* loaded from: classes14.dex */
public class t0 implements Comparable, Map.Entry {

    /* renamed from: d */
    public final Comparable f373520d;

    /* renamed from: e */
    public Object f373521e;

    /* renamed from: f */
    public final /* synthetic */ w0 f373522f;

    public t0(w0 w0Var, Comparable comparable, Object obj) {
        this.f373522f = w0Var;
        this.f373520d = comparable;
        this.f373521e = obj;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        return this.f373520d.compareTo(((t0) obj).f373520d);
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Comparable comparable = this.f373520d;
        if (comparable == null ? key == null : comparable.equals(key)) {
            Object obj2 = this.f373521e;
            Object value = entry.getValue();
            if (obj2 == null ? value == null : obj2.equals(value)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public Object getKey() {
        return this.f373520d;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return this.f373521e;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        Comparable comparable = this.f373520d;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f373521e;
        return (obj != null ? obj.hashCode() : 0) ^ iHashCode;
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        this.f373522f.b();
        Object obj2 = this.f373521e;
        this.f373521e = obj;
        return obj2;
    }

    public String toString() {
        String strValueOf = String.valueOf(this.f373520d);
        String strValueOf2 = String.valueOf(this.f373521e);
        StringBuilder sb6 = new StringBuilder(strValueOf.length() + 1 + strValueOf2.length());
        sb6.append(strValueOf);
        sb6.append("=");
        sb6.append(strValueOf2);
        return sb6.toString();
    }
}
