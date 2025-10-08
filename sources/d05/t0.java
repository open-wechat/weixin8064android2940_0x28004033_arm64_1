package d05;

import androidx.lifecycle.c1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* loaded from: classes8.dex */
public final class t0 extends HashMap {

    /* renamed from: d, reason: collision with root package name */
    public final v0 f207370d;

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f207371e;

    public t0(v0 store) {
        kotlin.jvm.internal.o.g(store, "store");
        this.f207370d = store;
        this.f207371e = new HashMap(0);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        synchronized (this.f207370d.f207377c) {
            if (this.f207370d.f207376b) {
                super.clear();
                this.f207370d.f207378d = true;
            }
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof String) {
            return super.containsKey((String) obj);
        }
        return false;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof c1) {
            return super.containsValue((c1) obj);
        }
        return false;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        c1 c1Var;
        if (!(obj instanceof String)) {
            return null;
        }
        String key = (String) obj;
        kotlin.jvm.internal.o.g(key, "key");
        synchronized (this.f207370d.f207377c) {
            c1Var = (c1) super.get(key);
        }
        return c1Var;
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof String) ? obj2 : (c1) super.getOrDefault((String) obj, (c1) obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        c1 c1Var;
        String key = (String) obj;
        c1 value = (c1) obj2;
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(value, "value");
        synchronized (this.f207370d.f207377c) {
            c1Var = (c1) super.put(key, value);
        }
        return c1Var;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (obj instanceof String) {
            return (c1) super.remove((String) obj);
        }
        return null;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Collection values() {
        Collection collectionValues;
        synchronized (this.f207370d.f207377c) {
            if (this.f207370d.f207376b) {
                collectionValues = new ArrayList(super.values());
            } else {
                collectionValues = this.f207371e.values();
                kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
            }
        }
        return collectionValues;
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if ((obj instanceof String) && (obj2 instanceof c1)) {
            return super.remove((String) obj, (c1) obj2);
        }
        return false;
    }
}
