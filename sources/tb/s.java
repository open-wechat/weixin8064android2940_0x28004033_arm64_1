package tb;

import java.util.Map;

/* loaded from: classes6.dex */
public abstract class s implements Map.Entry {
    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            x xVar = (x) this;
            Object key = entry.getKey();
            Object obj2 = xVar.f362945d;
            if (obj2 == key || (obj2 != null && obj2.equals(key))) {
                Object value = entry.getValue();
                Object obj3 = xVar.f362946e;
                if (obj3 == value || (obj3 != null && obj3.equals(value))) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        x xVar = (x) this;
        Object obj = xVar.f362945d;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = xVar.f362946e;
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        x xVar = (x) this;
        sb6.append(xVar.f362945d);
        sb6.append("=");
        sb6.append(xVar.f362946e);
        return sb6.toString();
    }
}
