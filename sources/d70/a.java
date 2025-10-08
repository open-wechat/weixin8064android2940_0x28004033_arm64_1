package d70;

import android.graphics.Bitmap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class a extends WeakHashMap {
    public final long a() {
        long jLongValue = 0;
        if (!isEmpty()) {
            Set setEntrySet = super.entrySet();
            o.f(setEntrySet, "<get-entries>(...)");
            Iterator it = setEntrySet.iterator();
            while (it.hasNext()) {
                Object value = ((Map.Entry) it.next()).getValue();
                o.f(value, "<get-value>(...)");
                jLongValue += ((Number) value).longValue();
            }
        }
        return jLongValue;
    }

    @Override // java.util.WeakHashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj == null ? true : obj instanceof Bitmap) {
            return super.containsKey((Bitmap) obj);
        }
        return false;
    }

    @Override // java.util.WeakHashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj == null ? true : obj instanceof Integer) {
            return super.containsValue((Integer) obj);
        }
        return false;
    }

    @Override // java.util.WeakHashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj == null ? true : obj instanceof Bitmap) {
            return (Integer) super.get((Bitmap) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj == null ? true : obj instanceof Bitmap) ? obj2 : (Integer) super.getOrDefault((Bitmap) obj, (Integer) obj2);
    }

    @Override // java.util.WeakHashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (obj == null ? true : obj instanceof Bitmap) {
            return (Integer) super.remove((Bitmap) obj);
        }
        return null;
    }

    @Override // java.util.AbstractMap
    public String toString() {
        Iterator it = super.entrySet().iterator();
        if (!it.hasNext()) {
            return "{}";
        }
        StringBuilder sb6 = new StringBuilder("{");
        while (true) {
            Map.Entry entry = (Map.Entry) it.next();
            o.d(entry);
            Integer num = (Integer) entry.getValue();
            sb6.append("Bm:");
            o.d(num);
            sb6.append(num.intValue());
            if (!it.hasNext()) {
                sb6.append('}');
                String string = sb6.toString();
                o.f(string, "toString(...)");
                return string;
            }
            sb6.append(", ");
        }
    }

    @Override // java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj == null ? true : obj instanceof Bitmap)) {
            return false;
        }
        if (obj2 != null ? obj2 instanceof Integer : true) {
            return super.remove((Bitmap) obj, (Integer) obj2);
        }
        return false;
    }
}
